pluginManagement {
    repositories {
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net/")
        }
        gradlePluginPortal()
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10"
}

stonecutter {
    create(getRootProject()) {
        versions("26.1", "26.2", "26.3", "26.4")
        vcsVersion = "26.3"
    }
}