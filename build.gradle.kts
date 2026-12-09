plugins {
    id("org.asciidoctor.jvm") version "5.2.0"
    id("org.asciidoctor.jvm.pdf") version "5.2.0"
}

repositories {
    mavenCentral()
}

version = state
group = "com.github.dmike16.docs"

asciidoc {
    publications {
        named("main") {
            sourceSet {
                // Replaces baseDirFollowsSourceFile()
                baseDir.baseDirFollowsSourceFiles()

                // Replaces sources { include(...) }
                sources {
                    include("curriculum-vitae-doc.adoc", "curriculum-vitae-doc-ita.adoc")
                }

                // Replaces attributes(mapOf(...))
                attributes {
                    add("pdf-themesdir", "src/docs/asciidoc/theme")
                    add("pdf-theme", "cvdm")
                    add("pdf-fontsdir", "src/docs/asciidoc/fonts")
                }
            }

            // Automatically enables PDF support and registers the 'asciidoctorPdf' task
            output("asciidoctorj", "pdf")
        }
    }
}