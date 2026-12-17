/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.classfile.*;
import java.lang.classfile.instruction.*;
import java.lang.constant.*;
import java.lang.reflect.AccessFlag;
import java.util.*;
import java.util.function.*;

import static java.lang.classfile.Opcode.*;
import static java.lang.constant.ConstantDescs.*;
import static org.lwjgl.system.ffm.BindingDiscovery.*;

/** Tracks the source of Class arguments in one method. A value is known only if all incoming paths agree. */
final class BindingArguments {

    private final List<CodeElement> code;
    private final Frame entry = new Frame();
    private final Map<Label, Frame> incoming = new HashMap<>();
    private boolean changed;

    BindingArguments(Class<?> owner, MethodModel method, CodeModel code) {
        this.code = code.elementList();
        // A handler may be entered from anywhere in its protected range. Start with unknown locals and exception.
        for (var handler : code.exceptionHandlers()) {
            incoming.put(handler.handler(), new Frame());
        }

        // Follow parameters only through static calls, where dispatch does not depend on the receiver.
        if (method.flags().has(AccessFlag.STATIC)) {
            var signature = method.methodTypeSymbol();
            int slot = 0;
            for (int i = 0; i < signature.parameterCount(); i++) {
                var type = signature.parameterType(i);
                if (type.equals(CD_Class)) {
                    entry.locals.put(slot, new Parameter(owner.describeConstable().orElseThrow(), method.methodName().stringValue(), signature, i));
                }
                slot += TypeKind.from(type).slotSize();
            }
        }
    }

    void scan(BiConsumer<Parameter, Source> found) {
        // Resolve back edges before reporting anything. A later iteration can invalidate an apparent constant.
        do {
            changed = false;
            walk(null);
        } while (changed);
        walk(found);
    }

    private void merge(Label target, Frame frame) {
        var previous = incoming.get(target);
        if (previous == null) {
            incoming.put(target, new Frame(frame));
            changed = true;
        } else if (previous.merge(frame)) {
            changed = true;
        }
    }

    private void walk(BiConsumer<Parameter, Source> found) {
        var frame = new Frame(entry);
        for (var element : code) {
            if (element instanceof LabelTarget target) {
                if (frame != null) {
                    merge(target.label(), frame);
                }
                var state = incoming.get(target.label());
                frame = state == null ? null : new Frame(state);
            } else if (frame != null && element instanceof Instruction instruction) {
                switch (instruction) {
                    case BranchInstruction branch -> {
                        var unconditional = branch.opcode() == GOTO || branch.opcode() == GOTO_W;
                        if (!unconditional) {
                            frame.pop(switch (branch.opcode()) {
                                case IF_ACMPEQ, IF_ACMPNE, IF_ICMPEQ, IF_ICMPNE, IF_ICMPLT, IF_ICMPGE, IF_ICMPGT, IF_ICMPLE -> 2;
                                default -> 1;
                            });
                        }
                        merge(branch.target(), frame);
                        if (unconditional) frame = null;
                    }
                    case LookupSwitchInstruction s -> {
                        targets(frame, s.defaultTarget(), s.cases());
                        frame = null;
                    }
                    case TableSwitchInstruction s -> {
                        targets(frame, s.defaultTarget(), s.cases());
                        frame = null;
                    }
                    case ReturnInstruction _, ThrowInstruction _ -> frame = null;
                    default -> frame.execute(instruction, found);
                }
            }
        }
    }

    private void targets(Frame frame, Label fallback, List<SwitchCase> cases) {
        frame.pop(1);
        merge(fallback, frame);
        for (var c : cases) {
            merge(c.target(), frame);
        }
    }

    private static final class Frame {
        final Map<Integer, Source> locals = new HashMap<>();
        // One entry per computational value, including long and double. null means unknown.
        final List<Source> stack = new ArrayList<>();

        Frame() {}

        Frame(Frame other) {
            locals.putAll(other.locals);
            stack.addAll(other.stack);
        }

        boolean merge(Frame other) {
            boolean changed = locals.entrySet().removeIf(e -> !e.getValue().equals(other.locals.get(e.getKey())));
            // An unsupported instruction can leave us tracking only a suffix of the stack.
            if (stack.size() != other.stack.size()) {
                changed |= !stack.isEmpty();
                stack.clear();
            } else {
                for (int i = 0; i < stack.size(); i++) {
                    if (stack.get(i) != null && !stack.get(i).equals(other.stack.get(i))) {
                        stack.set(i, null);
                        changed = true;
                    }
                }
            }
            return changed;
        }

        void pop(int count) {
            stack.subList(Math.max(0, stack.size() - count), stack.size()).clear();
        }

        void execute(Instruction instruction, BiConsumer<Parameter, Source> found) {
            switch (instruction) {
                case ConstantInstruction c -> stack.add(c.constantValue() instanceof ClassDesc type ? new Literal(type) : null);
                case LoadInstruction l -> stack.add(l.typeKind() == TypeKind.REFERENCE ? locals.get(l.slot()) : null);
                case StoreInstruction s -> {
                    var value = stack.isEmpty() ? null : stack.removeLast();
                    if (value == null) locals.remove(s.slot());
                    else locals.put(s.slot(), value);
                    if (s.typeKind().slotSize() == 2) locals.remove(s.slot() + 1);
                }
                case IncrementInstruction i -> locals.remove(i.slot());
                case InvokeInstruction call -> {
                    var signature = call.typeSymbol();
                    if (found != null && call.opcode() == INVOKESTATIC && candidate(call.method())) {
                        for (int i = 0; i < signature.parameterCount(); i++) {
                            int index = stack.size() - signature.parameterCount() + i;
                            if (signature.parameterType(i).equals(CD_Class) && index >= 0 && stack.get(index) != null) {
                                found.accept(new Parameter(call.owner().asSymbol(), call.name().stringValue(), signature, i), stack.get(index));
                            }
                        }
                    }
                    invoke(signature, call.opcode() != INVOKESTATIC);
                }
                case InvokeDynamicInstruction call -> invoke(call.typeSymbol(), false);
                case FieldInstruction f -> {
                    if (f.opcode() == PUTFIELD || f.opcode() == PUTSTATIC) pop(1);
                    if (f.opcode() == GETFIELD || f.opcode() == PUTFIELD) pop(1);
                    if (f.opcode() == GETFIELD || f.opcode() == GETSTATIC) stack.add(null);
                }
                case NewObjectInstruction _ -> stack.add(null);
                case NopInstruction _ -> {}
                case TypeCheckInstruction t when t.opcode() == CHECKCAST -> {}
                case TypeCheckInstruction _, ConvertInstruction _, NewPrimitiveArrayInstruction _, NewReferenceArrayInstruction _ -> replace(1);
                case NewMultiArrayInstruction a -> replace(a.dimensions());
                case ArrayLoadInstruction _ -> replace(2);
                case ArrayStoreInstruction _ -> pop(3);
                case OperatorInstruction op -> replace(switch (op.opcode()) {
                    case ARRAYLENGTH, INEG, LNEG, FNEG, DNEG -> 1;
                    default -> 2;
                });
                case MonitorInstruction _ -> pop(1);
                case StackInstruction s when s.opcode() == DUP -> stack.add(stack.isEmpty() ? null : stack.getLast());
                case StackInstruction s when s.opcode() == POP -> pop(1);
                default -> stack.clear(); // Never guess which earlier literal an unsupported operation left on the stack.
            }
        }

        void replace(int operands) {
            pop(operands);
            stack.add(null);
        }

        void invoke(MethodTypeDesc signature, boolean receiver) {
            pop(signature.parameterCount() + (receiver ? 1 : 0));
            if (!signature.returnType().equals(CD_void)) stack.add(null);
        }
    }
}
