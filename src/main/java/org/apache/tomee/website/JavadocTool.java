/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package org.apache.tomee.website;

import org.apache.openejb.loader.IO;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Runs the javadoc tool, or unpacks javadoc that was already released.
 *
 * The tool stops if a source file uses a type that is not on the classpath. The jars of
 * a released TomEE and the ones in javadoc-libraries.txt resolve nearly all of them. Files
 * that need other libraries are left out. If the log lists such files, add the libraries.
 */
final class JavadocTool {

    private static final int MAX_ATTEMPTS = 5;
    private static final Pattern ERROR = Pattern.compile("^(.+\\.java):\\d+: error: .*");

    private JavadocTool() {
    }

    static void generate(final Source source, final File cache, final File javaSources, final File output) {
        final String classpath = source.getJavadocLibraries() == null ? "" : classpath(source.getJavadocLibraries(), cache);

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            final List<String> log = run(command(javaSources, output, classpath));
            if (new File(output, "index.html").exists()) {
                System.out.println("Generated javadoc for " + source.getName());
                return;
            }

            final Set<String> unresolved = filesWithErrors(log);
            if (unresolved.isEmpty()) {
                log.forEach(System.out::println);
                break;
            }

            System.out.println("Javadoc for " + source.getName() + ": leaving out files with unresolved types: " + unresolved);
            unresolved.stream().map(File::new).forEach(IO::delete);
        }

        System.out.println("ERROR: No javadoc generated for " + source.getName());
    }

    static void extract(final String url, final File cache, final File output) {
        unzip(download(url, cache), output.toPath(), "META-INF/");
    }

    static Set<String> filesWithErrors(final List<String> log) {
        return log.stream()
                .map(ERROR::matcher)
                .filter(Matcher::matches)
                .map(matcher -> matcher.group(1))
                .collect(Collectors.toCollection(TreeSet::new));
    }

    private static List<String> command(final File javaSources, final File output, final String classpath) {
        final List<String> command = new ArrayList<>(List.of(
                Javadocs.getJavadocCommand().getAbsolutePath(),
                "-J-Duser.language=en", // the output is parsed
                "-quiet",
                "-notimestamp", // avoids needless updates of every file each time the generator runs
                "-Xdoclint:none",
                "-Xmaxerrs", "100000",
                "-tag", "example.en:a:Examples (en):",
                "-tag", "example.es:a:Examples (es):",
                "-tag", "example.pt:a:Examples (pt):",
                "-classpath", classpath,
                "-sourcepath", javaSources.getAbsolutePath(),
                "-d", output.getAbsolutePath(),
                "-encoding", "utf-8"
        ));

        for (final File directory : files(javaSources)) {
            if (!directory.isDirectory()) continue;
            command.add("-subpackages");
            command.add(directory.getName());
        }
        return command;
    }

    private static List<String> run(final List<String> command) {
        try {
            final Process process = new ProcessBuilder(command).redirectErrorStream(true).start();
            process.getOutputStream().close();
            final List<String> log = process.inputReader().lines().collect(Collectors.toList());
            process.waitFor();
            return log;
        } catch (final IOException e) {
            throw new UncheckedIOException("Command failed", e);
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Command failed", e);
        }
    }

    private static String classpath(final String url, final File cache) {
        final File zip = download(url, cache);
        final File directory = new File(zip.getPath() + "-content");
        if (!directory.exists()) unzip(zip, directory.toPath(), "webapps/");

        try (Stream<Path> paths = Files.walk(directory.toPath())) {
            final Stream<String> distribution = paths.filter(path -> path.toString().endsWith(".jar"))
                    .map(path -> path.toAbsolutePath().toString())
                    .sorted();
            return Stream.concat(distribution, additionalLibraries().map(library -> download(library, cache).getAbsolutePath()))
                    .collect(Collectors.joining(File.pathSeparator));
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static Stream<String> additionalLibraries() throws IOException {
        return IO.slurp(JavadocTool.class.getClassLoader().getResource("javadoc-libraries.txt")).lines()
                .map(String::trim)
                .filter(line -> !line.isEmpty() && !line.startsWith("#"))
                .map(JavadocTool::centralUrl);
    }

    static String centralUrl(final String coordinates) {
        final String[] parts = coordinates.split(":");
        return String.format("https://repo.maven.apache.org/maven2/%s/%s/%s/%2$s-%3$s.jar", parts[0].replace('.', '/'), parts[1], parts[2]);
    }

    private static File download(final String url, final File cache) {
        final File directory = new File(cache, "downloads");
        final File file = new File(directory, url.substring(url.lastIndexOf('/') + 1));
        if (file.exists()) return file;

        System.out.println("  > download " + url);
        final File partial = new File(directory, file.getName() + ".part");
        try {
            Files.createDirectories(directory.toPath());
            try (InputStream in = URI.create(url).toURL().openStream()) {
                Files.copy(in, partial.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
            Files.move(partial.toPath(), file.toPath());
            return file;
        } catch (final IOException e) {
            throw new UncheckedIOException("Unable to download " + url, e);
        }
    }

    private static void unzip(final File zip, final Path destination, final String excluded) {
        final Path root = destination.toAbsolutePath().normalize();
        try (ZipInputStream in = new ZipInputStream(Files.newInputStream(zip.toPath()))) {
            for (ZipEntry entry = in.getNextEntry(); entry != null; entry = in.getNextEntry()) {
                if (entry.isDirectory() || entry.getName().contains(excluded)) continue;

                final Path file = root.resolve(entry.getName()).normalize();
                if (!file.startsWith(root)) throw new IOException("Entry is outside of the archive: " + entry.getName());

                Files.createDirectories(file.getParent());
                Files.copy(in, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (final IOException e) {
            throw new UncheckedIOException("Unable to extract " + zip, e);
        }
    }

    private static List<File> files(final File directory) {
        final File[] files = directory.listFiles();
        return files == null ? Collections.emptyList() : List.of(files);
    }
}
