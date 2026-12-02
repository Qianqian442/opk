import java.util.Base64

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.guimei.esports"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.guimei.esports"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

tasks.register("prepareAvatar") {
    doLast {
        val encoded = rootProject.file("app/avatar.jpg.base64")
        val output = file("src/main/res/drawable-nodpi/avatar.jpg")
        output.parentFile.mkdirs()
        output.writeBytes(Base64.getDecoder().decode(encoded.readText().trim()))
    }
}
tasks.named("preBuild").configure { dependsOn("prepareAvatar") }
