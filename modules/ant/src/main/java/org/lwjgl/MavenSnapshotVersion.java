/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl;

import org.apache.tools.ant.*;
import org.w3c.dom.*;

import javax.xml.parsers.*;
import java.net.*;

public class MavenSnapshotVersion extends Task {

    private String url;
    private String classifier = "";
    private String extension  = "jar";
    private String property;
    private String sourcesProperty;

    @Override
    public void execute() {
        if (url == null) {
            throw new BuildException("Missing required attribute: url");
        }
        if (property == null) {
            throw new BuildException("Missing required attribute: property");
        }

        var metadata = parseMetadata();

        var version = findSnapshotVersion(metadata, normalizeClassifier(classifier), extension);
        if (version == null) {
            version = getSnapshotVersion(metadata);
        }
        setProperty(property, version);

        if (sourcesProperty != null) {
            var sourcesVersion = findSnapshotVersion(metadata, "sources", extension);
            setProperty(sourcesProperty, sourcesVersion == null ? version : sourcesVersion);
        }
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setClassifier(String classifier) {
        this.classifier = classifier == null ? "" : classifier;
    }

    public void setExtension(String extension) {
        this.extension = extension == null ? "jar" : extension;
    }

    public void setProperty(String property) {
        this.property = property;
    }

    public void setSourcesProperty(String sourcesProperty) {
        this.sourcesProperty = sourcesProperty;
    }

    private Document parseMetadata() {
        try {
            var connection = URI.create(url).toURL().openConnection();
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(15000);

            try (var input = connection.getInputStream()) {
                var factory = DocumentBuilderFactory.newInstance();
                factory.setExpandEntityReferences(false);
                setFeature(factory, "http://apache.org/xml/features/disallow-doctype-decl", true);
                setFeature(factory, "http://xml.org/sax/features/external-general-entities", false);
                setFeature(factory, "http://xml.org/sax/features/external-parameter-entities", false);
                setFeature(factory, "http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
                return factory.newDocumentBuilder().parse(input);
            }
        } catch (Exception e) {
            throw new BuildException("Failed to read Maven snapshot metadata: " + url, e);
        }
    }

    private static void setFeature(DocumentBuilderFactory factory, String feature, boolean value) throws ParserConfigurationException {
        factory.setFeature(feature, value);
    }

    private static String findSnapshotVersion(Document metadata, String classifier, String extension) {
        var snapshotVersions = metadata.getElementsByTagName("snapshotVersion");
        for (var i = 0; i < snapshotVersions.getLength(); i++) {
            var snapshotVersion    = (Element)snapshotVersions.item(i);
            var snapshotClassifier = getChildText(snapshotVersion, "classifier");
            if (snapshotClassifier == null) {
                snapshotClassifier = "";
            }
            if (classifier.equals(snapshotClassifier) && extension.equals(getChildText(snapshotVersion, "extension"))) {
                return requireChildText(snapshotVersion, "value");
            }
        }
        return null;
    }

    private static String getSnapshotVersion(Document metadata) {
        var root = metadata.getDocumentElement();

        var version = requireChildText(root, "version");
        if (!version.endsWith("-SNAPSHOT")) {
            throw new BuildException("Maven metadata version is not a snapshot: " + version);
        }

        var snapshots = metadata.getElementsByTagName("snapshot");
        if (snapshots.getLength() == 0) {
            throw new BuildException("Maven snapshot metadata does not include a <snapshot> element.");
        }

        var snapshot = (Element)snapshots.item(0);
        return version.substring(0, version.length() - "-SNAPSHOT".length()) + "-" +
               requireChildText(snapshot, "timestamp") + "-" +
               requireChildText(snapshot, "buildNumber");
    }

    private static String requireChildText(Element parent, String name) {
        var text = getChildText(parent, name);
        if (text == null) {
            throw new BuildException("Maven snapshot metadata is missing <" + name + ">.");
        }
        return text;
    }

    private static String getChildText(Element parent, String name) {
        var children = parent.getChildNodes();
        for (var i = 0; i < children.getLength(); i++) {
            var child = children.item(i);
            if (child instanceof Element && name.equals(child.getNodeName())) {
                return child.getTextContent().trim();
            }
        }
        return null;
    }

    private static String normalizeClassifier(String classifier) {
        while (classifier.startsWith("-")) {
            classifier = classifier.substring(1);
        }
        return classifier;
    }

    private void setProperty(String name, String value) {
        log(name + " = " + value, Project.MSG_VERBOSE);
        getProject().setProperty(name, value);
    }

}
