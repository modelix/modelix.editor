import org.jetbrains.intellij.platform.gradle.extensions.IntelliJPlatformExtension
import org.jetbrains.intellij.platform.gradle.tasks.BuildPluginTask
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.plugin.KotlinMultiplatformPluginWrapper
import org.jetbrains.kotlin.gradle.plugin.KotlinPluginWrapper
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnLockMismatchReport
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootEnvSpec
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootExtension
import org.modelix.gradle.mpsplatform.copyMps

buildscript {
    dependencies {
        classpath(libs.modelix.build.tools.lib)
    }
}

plugins {
    `maven-publish`
    id("com.dorongold.task-tree") version "4.0.2"
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.kotlin.rpc) apply false
    alias(libs.plugins.modelix.mps.platform) apply false
    alias(libs.plugins.modelix.mps.plugin) apply false
    alias(libs.plugins.npm.publish) apply false
}

group = "org.modelix"
description = "KernelF editor implemented with Modelix "
version = computeVersion()
println("Version: $version")

fun computeVersion(): String {
    // The released version is owned by release-please and kept in
    // .release-please-manifest.json. Release builds publish that version
    // verbatim; every other build appends -SNAPSHOT.
    //
    // -PreleaseVersion=<version> overrides everything and is used by the manual
    // tag publish (publish.yml), where the pushed tag is the source of truth.
    (project.findProperty("releaseVersion") as String?)
        ?.trim()
        ?.takeIf { it.isNotEmpty() }
        ?.let { return it }

    val baseVersion = readReleaseManifestVersion()
    return if (project.findProperty("release") == "true") baseVersion else "$baseVersion-SNAPSHOT"
}

@Suppress("UNCHECKED_CAST")
fun readReleaseManifestVersion(): String {
    val manifestFile = file(".release-please-manifest.json")
    val manifest = groovy.json.JsonSlurper().parse(manifestFile) as Map<String, String>
    return manifest["."] ?: error("No \".\" entry in ${manifestFile.name}")
}

val tsModelApiPath = rootDir.parentFile.resolve("modelix.core").resolve("ts-model-api")
val tsModelApiVersion = libs.versions.modelixCore.get()
// if (tsModelApiPath.exists()) "file:${tsModelApiPath.absolutePath}" else libs.versions.modelixCore.get()
ext.set("ts-model-api.version", tsModelApiVersion)

subprojects {
    apply(plugin = "maven-publish")
    version = rootProject.version
    group = rootProject.group

    repositories {
        maven { url = uri("https://artifacts.itemis.cloud/repository/maven-mps/") }
        mavenCentral()
        mavenLocal()
    }
}

allprojects {
    publishing {
        repositories {
            if (project.hasProperty("artifacts.itemis.cloud.user")) {
                maven {
                    name = "itemis"
                    url =
                        if (version.toString().contains("SNAPSHOT")) {
                            uri("https://artifacts.itemis.cloud/repository/maven-mps-snapshots/")
                        } else {
                            uri("https://artifacts.itemis.cloud/repository/maven-mps-releases/")
                        }
                    credentials {
                        username = project.findProperty("artifacts.itemis.cloud.user").toString()
                        password = project.findProperty("artifacts.itemis.cloud.pw").toString()
                    }
                }
            }
        }
    }
}

subprojects {
    val sourceFile = rootDir.resolve(".npmrc")
    val targetFile = projectDir.resolve(".npmrc")
    if (!targetFile.exists() && sourceFile.exists() && projectDir.resolve("package.json").exists()) {
        sourceFile.copyTo(targetFile)
    }

    // The Kotlin API version requires the stdlib of MPS 2025.1, but org.modelix.mps.plugin also allows MPS 2024.x.
    plugins.withId("org.modelix.mps.plugin") {
        extensions.configure<IntelliJPlatformExtension> {
            pluginConfiguration.ideaVersion.sinceBuild.set("251")
        }

        // MPS loads some classes of the stdlib, like kotlin.time.Duration, from its own stdlib 2.1, even for a plugin
        // that bundles a newer one. The bundled stdlib has to work with them, which 2.3 and newer don't, because they
        // call internal members of Duration that 2.1 doesn't have. kotlin-reflect has to match the stdlib.
        val pluginClasspaths =
            setOf(
                "compileClasspath",
                "runtimeClasspath",
                "intellijPlatformRuntimeClasspath",
                "intellijPlatformSandboxRuntimeClasspath",
            )
        configurations.matching { it.name in pluginClasspaths }.configureEach {
            resolutionStrategy.eachDependency {
                if (requested.group == "org.jetbrains.kotlin" &&
                    (requested.name.startsWith("kotlin-stdlib") || requested.name == "kotlin-reflect")
                ) {
                    useVersion("2.2.21")
                }
            }
        }
    }

    val kotlinApiVersion = org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_2_1
    plugins.withType<JavaPlugin> {
        extensions.configure<JavaPluginExtension> {
            toolchain {
                languageVersion.set(JavaLanguageVersion.of(17))
            }
        }
    }

    plugins.withType<KotlinPluginWrapper> {
        extensions.configure<KotlinJvmProjectExtension> {
            jvmToolchain(17)
            sourceSets.all {
                if (!name.lowercase().contains("test")) {
                    languageSettings {
                        apiVersion = kotlinApiVersion.version
                    }
                }
            }
        }
    }

    plugins.withType<KotlinMultiplatformPluginWrapper> {
        extensions.configure<KotlinMultiplatformExtension> {
            jvmToolchain(17)
            sourceSets.all {
                if (!name.lowercase().contains("test")) {
                    languageSettings {
                        apiVersion = kotlinApiVersion.version
                    }
                }
            }
        }
    }
}

rootProject.plugins.withType(org.jetbrains.kotlin.gradle.targets.js.yarn.YarnPlugin::class.java) {
    rootProject.the<YarnRootExtension>().yarnLockMismatchReport =
        YarnLockMismatchReport.WARNING // NONE | FAIL
    rootProject.the<YarnRootExtension>().reportNewYarnLock = false // true
    rootProject.the<YarnRootExtension>().yarnLockAutoReplace = false // true
    // Since 1.22.20, yarn refuses to run if the nearest package.json with a "packageManager" field asks for another
    // package manager. build/js/package.json has none, so yarn finds the one of the pnpm workspace in the root folder.
    rootProject.the<YarnRootEnvSpec>().version.set("1.22.19")
}

copyMps()

// make all 'packJsPackage' tasks depend on all 'kotlinNodeJsSetup' tasks, because gradle complained about this being missing
tasks.register<Task>("setupNodeEverywhere") {
    dependsOn(":kernelf-apigen:kotlinNodeJsSetup")
    dependsOn(":kernelf-editor:kotlinNodeJsSetup")
    dependsOn(":parser:kotlinNodeJsSetup")
    dependsOn(":projectional-editor:kotlinNodeJsSetup")
    dependsOn(":projectional-editor-ssr-client:kotlinNodeJsSetup")
    dependsOn(":projectional-editor-ssr-client-lib:kotlinNodeJsSetup")
    dependsOn(":projectional-editor-ssr-common:kotlinNodeJsSetup")
}

// Makes `:modelix.editor:installMpsDevPlugins` work from the composite build, where a task path doesn't include
// subprojects.
tasks.register("installMpsDevPlugins") {
    dependsOn(provider { subprojects.mapNotNull { it.tasks.findByName("installMpsDevPlugins") } })
}

val packageAllPlugins =
    tasks.register<Zip>("packageAllPlugins") {
        archiveBaseName = "all-editor-plugins"
        subprojects.forEach { subproject ->
            subproject.plugins.withId("org.jetbrains.intellij.platform") {
                val buildPluginTask = subproject.tasks.named<BuildPluginTask>("buildPlugin")
                dependsOn(buildPluginTask)
                from(zipTree(buildPluginTask.flatMap { it.archiveFile }))
            }
        }
    }

// publish all-editor-plugins.zip to GitHub packages to make it appear on the releases page
publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "all-editor-plugins"
            artifact(packageAllPlugins) {
                extension = "zip"
            }
        }
    }
}
