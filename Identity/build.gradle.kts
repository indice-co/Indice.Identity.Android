import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.jetbrainsKotlinAndroid)
    alias(libs.plugins.vanniktech.publish)
}

//publishing {
//    publications {
//        register<MavenPublication>("release") {
//            groupId = "gr.indice"
//            artifactId = "identity"
//            version = "1.0.1"
//
//            afterEvaluate {
//                from(components["release"])
//            }
//        }
//    }
//    repositories {
//        /*maven {
//            name = "Identity"
//            url = uri("https://maven.pkg.github.com/indice-co/Indice.Identity.Android")
//            credentials {
//                val props = Properties()
//                if (file("config/github.properties").exists()) {
//                    props.load(FileInputStream(file("config/github.properties")))
//                }
//                username = props.getProperty("GITHUB_USER_NAME") ?: ""
//                password = props.getProperty("GITHUB_TOKEN") ?: ""
//            }
//        }*/
//    }
//}

val libVersion = (findProperty("libVersion") as String?) ?: "1.0.3"

mavenPublishing {
    publishToMavenCentral()
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()   // only when a key is set (CI)
    }

    coordinates("gr.indice", "identity.android", libVersion)

    pom {
        name.set("Android Identity")
        description.set("Indice identity for Android")
        url.set("https://github.com/indice-co/Indice.Identity.Android")

        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/licenses/MIT")
            }
        }
        developers {
            developer {
                id.set("indice-co")
                name.set("Indice")
                url.set("https://www.indice.gr")
            }
        }
        scm {
            url.set("https://github.com/indice-co/Indice.Identity.Android")
            connection.set("scm:git:git://github.com/indice-co/Indice.Identity.Android.git")
            developerConnection.set("scm:git:ssh://git@github.com/indice-co/Indice.Identity.Android.git")
        }
    }
}

android {
    namespace = "gr.indice.identity"
    compileSdk = 37

    defaultConfig {
        minSdk = 26

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures {
        buildConfig = true
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
        }
    }

//    publishing {
//        singleVariant("release") {
//            withJavadocJar()
//        }
//    }
}

dependencies {
    api(libs.retrofit)
    api(libs.converter.moshi)
    api(libs.logging.interceptor)
    api(libs.moshi.kotlin)

    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.gson)
}