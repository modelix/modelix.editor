pluginManagement {
    repositories {
        gradlePluginPortal()
        maven { url = uri("https://artifacts.itemis.cloud/repository/maven-mps/") }
        mavenCentral()
        mavenLocal()
    }
    dependencyResolutionManagement {
        repositories {
            gradlePluginPortal()
            maven { url = uri("https://artifacts.itemis.cloud/repository/maven-mps/") }
            mavenCentral()
            mavenLocal()
        }
        versionCatalogs {
            create("coreLibs") {
                val modelixCoreVersion =
                    file("gradle/libs.versions.toml")
                        .readLines()
                        .first { it.startsWith("modelixCore = ") }
                        .substringAfter('"')
                        .substringBefore('"')
                from("org.modelix:core-version-catalog:$modelixCoreVersion")
            }
        }
    }
}

rootProject.name = "modelix.editor"

// The Kotlin/JS npm resolver looks up the builds that provide JS dependencies in this build's own included builds,
// not in the ones of the composite build. Including them here as well makes them visible to it.
if (gradle.parent != null) {
    file("../modelix.core").takeIf { it.isDirectory }?.let { includeBuild(it) }
    file("../modelix.incremental").takeIf { it.isDirectory }?.let { includeBuild(it) }
}

include("editor-common-mps")
include("kernelf-editor")
include("kernelf-apigen")
include("kernelf-ssr-demo")
include("projectional-editor")
include("mps")
include("mps-image-editor-server")
include("parser")
include("projectional-editor-ssr-client")
include("projectional-editor-ssr-client-lib")
include("projectional-editor-ssr-common")
include("projectional-editor-ssr-mps")
include("projectional-editor-ssr-mps-languages")
include("projectional-editor-ssr-server")
include("react-ssr-client")
include("react-ssr-mps")
include("react-ssr-mps-test")
include("react-ssr-server")
include("reverse-mpsadapters")
