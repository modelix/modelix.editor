import dev.petuska.npm.publish.task.NpmPackTask
import org.jetbrains.kotlin.gradle.dsl.JsSourceMapEmbedMode
import org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsSetupTask

plugins {
    kotlin("multiplatform")
    `maven-publish`
    alias(libs.plugins.npm.publish)
}

kotlin {
    js(IR) {
        compilerOptions {
            sourceMapEmbedSources = JsSourceMapEmbedMode.SOURCE_MAP_SOURCE_CONTENT_INLINING
        }
        browser {
            commonWebpackConfig {
                cssSupport {
                    enabled.set(true)
                }
            }
        }
        binaries.library()
        generateTypeScriptDefinitions()
        useCommonJs()
    }

    sourceSets {
        jsMain {
            dependencies {
                implementation(project(":projectional-editor"))
                implementation(project(":projectional-editor-ssr-common"))
                implementation(libs.ktor.client.core)
                implementation(libs.ktor.client.websockets)
                implementation(libs.ktor.client.js)
                implementation(libs.kotlin.html)
                implementation(libs.modelix.model.api)
                implementation(libs.kotlin.logging)
                implementation(libs.kotlinx.rpc.krpc.ktor.client)
                implementation(libs.kotlinx.rpc.krpc.serialization.json)
            }
        }
        jsTest {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}

npmPublish {
    // The default of npm-publish 3.5.3 uses NodeJsSetupTask.destination, which was removed in Kotlin 2.4.
    nodeHome.fileProvider(
        tasks.named<NodeJsSetupTask>("kotlinNodeJsSetup").flatMap { it.destinationProvider.asFile },
    )
//    registries {
//        register("itemis-npm-open") {
//            uri.set("https://artifacts.itemis.cloud/repository/npm-open")
//            System.getenv("NODE_AUTH_TOKEN").takeIf { !it.isNullOrBlank() }?.let {
//                authToken.set(it)
//            }
//        }
//    }
    packages {
        named("js") {
            packageJson {
                name.set("@modelix/projectional-editor-ssr-client-lib")
                homepage.set("https://modelix.org/")
                repository {
                    type.set("git")
                    url.set("https://github.com/modelix/modelix.editor.git")
                    directory.set(project.name)
                }
            }
        }
    }
}

tasks.register("packageWithoutVersion", Copy::class.java) {
    dependsOn("packJsPackage")
    from(tasks.named("packJsPackage", NpmPackTask::class.java).map { it.outputFile })
    into(project.layout.buildDirectory.dir("packages")).rename { "${project.name}.tgz" }
}

tasks.named("packJsPackage") { dependsOn(":setupNodeEverywhere") }
