/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator.util;

import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public final class URLValidator {

    private static final Pattern LINK = Pattern.compile("href=\"([^\"]+)\"");

    private static final Set<URL> LINKS = new HashSet<>();

    private URLValidator() { }

    static void main(String[] args) throws IOException {
        HttpURLConnection.setFollowRedirects(false);

        if (0 < args.length) {
            parseDirectory(Paths.get("modules/lwjgl", args[0], "src/generated/java/org/lwjgl"));
        } else {
            try (var modules = Files.list(Paths.get("modules/lwjgl"))) {
                modules
                    .map(it -> it.resolve("src/generated/java/org/lwjgl"))
                    .filter(Files::isDirectory)
                    .forEach(URLValidator::parseDirectory);
            }
        }

        System.out.println("Found " + LINKS.size() + " links.");
        System.out.println("Testing...");
        System.out.println();

        LINKS
            .parallelStream()
            .forEach(URLValidator::checkURL);
    }

    public static void checkURL(URL url) {
        var location = new String[1];

        var status = checkURL(url, "HEAD", location);
        if (status == HttpURLConnection.HTTP_FORBIDDEN) {
            status = checkURL(url, "GET", location);
        }

        if (status == HttpURLConnection.HTTP_OK) {
            return;
        }

        if (!url.toString().startsWith("https://docs.gl")) {
            System.err.println(status == HttpURLConnection.HTTP_MOVED_PERM
                ? "301: " + url + "\n  -> " + location[0]
                : status + ": " + url
            );
        }
    }

    public static int checkURL(URL url, String method, String[] location) {
        try {
            var cnx = (HttpURLConnection)url.openConnection();

            cnx.setRequestProperty(
                "User-Agent",
                "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/62.0.3202.94 Safari/537.36"
            );
            cnx.setRequestMethod(method);

            try {
                return cnx.getResponseCode();
            } finally {
                location[0] = cnx.getHeaderField("Location");
                cnx.disconnect();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        }
    }

    private static void parseDirectory(Path path) {
        try (var files = Files.list(path)) {
            files
                .forEach((it) -> {
                    try {
                        if (Files.isDirectory(it)) {
                            parseDirectory(it);
                        } else if (Files.isRegularFile(it)) {
                            parseFile(it);
                        } else {
                            System.err.println("Invalid file: " + it);
                        }
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void parseFile(Path path) throws IOException {
        var source = Files.readString(path);

        var matcher = LINK.matcher(source);
        while (matcher.find()) {
            try {
                LINKS.add(URI.create(matcher.group(1)).toURL());
            } catch (MalformedURLException e) {
                System.err.println("Malformed URL: " + matcher.group(1) + " (" + path + ")");
            }
        }

    }

}