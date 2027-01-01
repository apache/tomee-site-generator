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
import java.util.List;
import java.util.Set;

/**
 * Creates the content of docs.html
 */
public class VersionsIndex {

    private static final Set<String> ALIASES = Set.of("master", "main", "latest");

    private static final String GUIDES = """
            <h2 id="guides">Guides</h2>
            <div class="boxes">
              <div class="box accent-violet">
                <h3><i class="fa fa-cogs" aria-hidden="true"></i> Administration</h3>
                <ul>
                  <li><i class="fa fa-fw fa-sliders" aria-hidden="true"></i> <a href="latest/docs/admin/configuration/index.html">Server configuration</a></li>
                  <li><i class="fa fa-fw fa-folder-open-o" aria-hidden="true"></i> <a href="latest/docs/admin/file-layout.html">Directory structure</a></li>
                  <li><i class="fa fa-fw fa-share-alt" aria-hidden="true"></i> <a href="latest/docs/admin/cluster/index.html">Clustering and high availability</a></li>
                  <li><i class="fa fa-fw fa-check-square-o" aria-hidden="true"></i> <a href="latest/docs/advanced/setup/index.html">Setup for production</a></li>
                </ul>
              </div>
              <div class="box accent-red">
                <h3><i class="fa fa-code" aria-hidden="true"></i> Development</h3>
                <ul>
                  <li><i class="fa fa-fw fa-desktop" aria-hidden="true"></i> <a href="latest/docs/developer/ide/index.html">IDEs</a></li>
                  <li><i class="fa fa-fw fa-flask" aria-hidden="true"></i> <a href="latest/docs/developer/testing/index.html">Testing</a></li>
                  <li><i class="fa fa-fw fa-wrench" aria-hidden="true"></i> <a href="latest/docs/developer/tools/index.html">Build tools and plugins</a></li>
                  <li><i class="fa fa-fw fa-sitemap" aria-hidden="true"></i> <a href="latest/docs/developer/classloading/index.html">Class loading</a></li>
                </ul>
              </div>
              <div class="box accent-orange">
                <h3><i class="fa fa-rocket" aria-hidden="true"></i> Advanced</h3>
                <ul>
                  <li><i class="fa fa-fw fa-exchange" aria-hidden="true"></i> <a href="latest/docs/developer/configuration/cxf.html">REST and web services with CXF</a></li>
                  <li><i class="fa fa-fw fa-envelope-o" aria-hidden="true"></i> <a href="latest/docs/advanced/jms/jms-configuration.html">JMS and message-driven beans</a></li>
                  <li><i class="fa fa-fw fa-plug" aria-hidden="true"></i> <a href="latest/docs/advanced/client/jndi.html">JNDI clients</a></li>
                  <li><i class="fa fa-fw fa-archive" aria-hidden="true"></i> <a href="latest/docs/advanced/shading/index.html">Fat jars</a></li>
                </ul>
              </div>
            </div>
            """;

    // Created the index content for http://localhost:8080/docs.html
    public static void prepare(final Sources sources) {
        final StringBuilder versions = new StringBuilder();
        final StringBuilder apis = new StringBuilder();

        for (final Source source : sources.getSources()) {
            if (ALIASES.contains(source.getName())) continue;

            if (source.getName().startsWith("tomee-")) {
                versions.append(versionCard(sources, source));
            } else if (hasJavadoc(sources, source)) {
                apis.append(apiCard(source));
            }
        }

        final String index = ":jbake-type: page\n"
                + ":jbake-status: published\n"
                + ":jbake-title: Apache TomEE Documentation\n"
                + "\n"
                + "++++\n"
                + "<h2 id=\"versions\">Versions</h2>\n"
                + "<div class=\"boxes\">\n" + versions + "</div>\n"
                + GUIDES
                + (apis.isEmpty() ? "" : "<h2 id=\"api\">API reference</h2>\n<div class=\"boxes boxes-small\">\n" + apis + "</div>\n")
                + "++++\n";

        try {
            IO.copy(IO.read(index), new File(sources.getJbake(), "content/documentation.adoc"));
            IO.copy(IO.read(index), new File(sources.getJbake(), "content/docs.adoc"));
        } catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static String versionCard(final Sources sources, final Source source) {
        final String name = source.getName();
        final boolean stable = "Stable".equals(source.getLabel());

        final StringBuilder card = new StringBuilder();
        card.append("<div class=\"box ").append(stable ? "accent-red" : "accent-violet").append("\">\n");
        card.append("<h3><i class=\"fa fa-server\" aria-hidden=\"true\"></i> ").append(displayName(name));
        if (source.getLabel() != null) {
            card.append(" <span class=\"box-label\">").append(source.getLabel()).append("</span>");
        }
        card.append("</h3>\n");
        if (source.getDescription() != null) {
            card.append("<p>").append(source.getDescription()).append("</p>\n");
        }

        card.append("<ul class=\"box-links\">\n");
        final File docs = sources.getJbakeContentDestFor(source, "docs");
        if (docs.list().length > 0) {
            card.append(link(name + "/docs/", "fa-book", "Documentation", ""));
        }

        final List<String> languages = VersionIndex.obtainListOfExamplesLanguages(sources.getJbakeContentDestFor(source, ""));
        if (!languages.isEmpty()) {
            final StringBuilder translations = new StringBuilder();
            languages.stream()
                    .filter(language -> !"en".equalsIgnoreCase(language))
                    .sorted()
                    .forEach(language -> translations.append(String.format(
                            " <a class=\"box-language\" href=\"%s/%s/examples/\" hreflang=\"%s\">%s</a>", name, language, language, language)));
            card.append(link(name + "/examples/", "fa-file-code-o", "Examples", translations.toString()));
        }

        if (hasJavadoc(sources, source)) {
            card.append(link(name + "/javadoc/", "fa-list-alt", "Javadoc", ""));
        }
        card.append("</ul>\n</div>\n");
        return card.toString();
    }

    private static String apiCard(final Source source) {
        return String.format("<a class=\"box accent-orange\" href=\"%s/javadoc/\"><h3><i class=\"fa %s\" aria-hidden=\"true\"></i> %s</h3><p>Javadoc</p></a>%n",
                source.getName(), source.getName().startsWith("jakartaee-") ? "fa-cubes" : "fa-cube", displayName(source.getName()));
    }

    private static String link(final String href, final String icon, final String text, final String suffix) {
        return String.format("<li><i class=\"fa fa-fw %s\" aria-hidden=\"true\"></i> <a href=\"%s\">%s</a>%s</li>%n", icon, href, text, suffix);
    }

    private static boolean hasJavadoc(final Sources sources, final Source source) {
        return new File(sources.getGeneratedDestFor(source, "javadoc"), "index.html").exists();
    }

    static String displayName(final String name) {
        return name.replace("tomee-", "TomEE ")
                .replace("jakartaee-", "Jakarta EE ")
                .replace("microprofile-", "MicroProfile ");
    }
}
