@file:Suppress("OPT_IN_USAGE")

import dev.icerock.gradle.MRVisibility
import org.jetbrains.kotlin.gradle.plugin.mpp.NativeBuildType

plugins {
    kotlin(KmmPlugins.MULTIPLATFORM_PLUGIN)
    kotlin(KmmPlugins.COCOAPODS_PLUGIN)
    id(KmmPlugins.ANDROID_LIBRARY_PLUGIN)
    id(KmmPlugins.COMPOSE_PLUGIN) version KmmVersions.COMPOSE
    id(KmmPlugins.COMPOSE_KOTLIN_PLUGIN) version KmmVersions.KOTLIN
    id(KmmPlugins.SERIALIZATION_PLUGIN)
    id(KmmPlugins.PARCELIZE_PLUGIN)
    id(KmmPlugins.MOKO_RESOURCES_PLUGIN)
    id(KmmPlugins.SWIFT_KLIB)
    id(KmmPlugins.MAVEN_PUBLISH)
    id(KmmPlugins.SIGNING)
}

kotlin {
    applyDefaultHierarchyTemplate()

    iosX64()
    iosArm64()
    iosSimulatorArm64()

    androidTarget {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
        publishAllLibraryVariants()
        publishLibraryVariantsGroupedByFlavor = true
    }
    cocoapods {
        version = "1.0.0"
        summary = "Shared Module"
        homepage = "Module Homepage"
        ios.deploymentTarget = "14.1"
        podfile = project.file("../iosApp/Podfile")
        framework {
            baseName = Configs.CORE_APP_FRAMEWORK_NAME
        }
        // TODO(ios push): when wiring the iOS build, add the FirebaseMessaging pod
        // (KMPNotifier's iOS path needs it) and `export` KMP_NOTIFIER on the framework
        // so Swift can reach it:  pod("FirebaseMessaging"); framework { export(KmmDependencies.kmpNotifier.KMP_NOTIFIER) }
        xcodeConfigurationToNativeBuildType["Debug"] = NativeBuildType.RELEASE
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                api(KmmDependencies.Compose.RUNTIME)
                api(KmmDependencies.Compose.FOUNDATION)
                api(KmmDependencies.Compose.MATERIAL)
                api(KmmDependencies.Compose.MATERIAL3)
                api(KmmDependencies.Compose.ANIMATION)
                api(KmmDependencies.Compose.ANIMATION_GRAPHICS)
                api(KmmDependencies.Compose.EXTENDED_ICONS)
                api(KmmDependencies.Compose.RESOURCES)
                api(KmmDependencies.Voyager.NAVIGATOR)
                api(KmmDependencies.Voyager.BOTTOM_SHEET)
                api(KmmDependencies.Voyager.TAB_NAVIGATOR)
                api(KmmDependencies.Voyager.SCREEN_MODEL)
                api(KmmDependencies.Koin.CORE)
                api(KmmDependencies.Koin.COMPOSE)
                api(KmmDependencies.Moko.RESOURCES)
                api(KmmDependencies.Moko.RESOURCES_COMPOSE)
                api(KmmDependencies.Kotlin.DATE_TIME)
                api(KmmDependencies.Kotlin.COLLECTIONS)
                api(KmmDependencies.Coil.CORE)
                api(KmmDependencies.Coil.COMPOSE)
                api(KmmDependencies.Coil.NETOWRK)
                api(KmmDependencies.Coil.SVG)
                api(KmmDependencies.Util.COMPOTTIE)
                api(KmmDependencies.KOTOR.CORE)
                api(KmmDependencies.KOTOR.CLIENT_SERIALIZATION)
                api(KmmDependencies.KOTOR.KTOR_KOTLIN_SERIALIZATION)
                api(KmmDependencies.KOTOR.CONTENT_NEGOTIATION)
                api(KmmDependencies.KOTOR.LOGGING)
                api(KmmDependencies.KOTOR.NAPIER)

                //Using api so that the android app can use it as well
                api(KmmDependencies.RushWolf.SETTINGS)
                api(KmmDependencies.RushWolf.SETTINGS_NO_ARG)
                api(KmmDependencies.RushWolf.SETTINGS_SERIALIZATION)
                api(KmmDependencies.RushWolf.SETTINGS_COROUTINES)
                implementation(KmmDependencies.Util.STATELY_COMMON)

                // uuid for the notification
                implementation(KmmDependencies.Util.UUID)

                // git live analytics
                api(KmmDependencies.GitLive.ANALYTICS)
                api(KmmDependencies.GitLive.CRASHLYTICS)
                api(KmmDependencies.GitLive.PERFORMANCE)
                api(KmmDependencies.Peekaboo.PEEKABOO_IMAGE_PICKER)

                // FCM/APNs push notifications (KMPNotifier). `api` so consumer apps reach it.
                api(KmmDependencies.kmpNotifier.KMP_NOTIFIER)

                //convert HTML to text
                api(KmmDependencies.ksoup.KSOUP)
            }
        }

        val androidMain by getting {
            dependsOn(commonMain)
            dependencies {
                api(KmmDependencies.Compose.UI_TOOLING)
                api(KmmDependencies.AndroidX.ACTIVITY_COMPOSE)
                api(KmmDependencies.AndroidX.APP_COMPAT)
                api(KmmDependencies.AndroidX.CORE_KTS)
                api(KmmDependencies.AndroidX.SECURITY_CRYPTO)
                api(KmmDependencies.AndroidX.SPLASH_SCREEN)
                api(KmmDependencies.Koin.ANDROID)
                api(KmmDependencies.Koin.ANDROID_COMPOSE)
                api(KmmDependencies.Voyager.KOIN)
                api(KmmDependencies.Coil.ANDROID_COMPOSE)
                api(KmmDependencies.Coil.ANDROID_GIF)
                api(KmmDependencies.Util.ANDROID_IMAGE_PICKER)
                api(KmmDependencies.Util.ANDROID_CROPPER)
                api(KmmDependencies.KOTOR.ANDROID)
                api(KmmDependencies.KOTOR.OKHTTP)

                // Socket.IO transport (Android side of the realtime component).
                // Exclude the bundled org.json — Android already ships it, and a
                // duplicate breaks the build.
                implementation("io.socket:socket.io-client:2.1.0") {
                    exclude(group = "org.json", module = "json")
                }
            }
        }


        val iosMain by getting {
            dependsOn(commonMain)
            dependencies {
                api(KmmDependencies.Compose.MATERIAL)
                api(KmmDependencies.Moko.PARCELIZE)
                api(KmmDependencies.KOTOR.IOS)
                api(KmmDependencies.KOTOR.DARWIN)

                api("com.rickclephas.kmp:nserror-kt:0.2.0")
                implementation(KmmDependencies.Util.UUID)
            }
        }
    }
}

android {
    namespace = Configs.nameSpace
    compileSdk = Configs.compileSdkVersion
    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
    sourceSets["main"].resources.srcDirs("src/commonMain/resources")

    defaultConfig { minSdk = Configs.minSdkVersion }

    compileOptions {
        sourceCompatibility = KmmVersions.JVM
        targetCompatibility = KmmVersions.JVM
    }
    kotlin { jvmToolchain(KmmVersions.JVM.toString().toInt()) }
}

multiplatformResources {
    resourcesPackage.set(Configs.applicationId)
    resourcesClassName.set("CoreMR") // optional, default MR
    resourcesVisibility.set(MRVisibility.Internal)
    iosMinimalDeploymentTarget.set("14.1")
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

afterEvaluate {
    listOf(
        "androidDebugSourcesJar", "androidReleaseSourcesJar",
        "iosX64SourcesJar", "iosSimulatorArm64SourcesJar",
        "iosArm64SourcesJar", "sourcesJar"
    ).forEach { taskName ->
        tasks.named(taskName) {
            dependsOn("generateMRandroidMain")
            dependsOn("generateMRiosSimulatorArm64Main")
        }
    }
}