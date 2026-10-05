// C entry points for the inline C++ quantizers, used by LWJGL's reference tests.
#include "meshoptimizer.h"

extern "C" int meshopt_quantizeUnorm_ref(float v, int N)
{
	return meshopt_quantizeUnorm(v, N);
}

extern "C" int meshopt_quantizeSnorm_ref(float v, int N)
{
	return meshopt_quantizeSnorm(v, N);
}
