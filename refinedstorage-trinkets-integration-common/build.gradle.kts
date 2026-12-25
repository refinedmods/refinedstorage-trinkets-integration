plugins {
    id("com.refinedmods.refinedarchitect.common")
}

repositories {
    maven {
        name = "Refined Storage"
        url = uri("https://maven.creeperhost.net")
        content {
            includeGroup("com.refinedmods.refinedstorage")
        }
    }
    maven {
        name = "Trinkets"
        url = uri("https://maven.nucleoid.xyz/releases")
        content {
            includeGroup("eu.pb4")
        }
    }
    mavenCentral()
}

refinedarchitect {
    common()
    publishing {
        maven = true
    }
}

base {
    archivesName.set("refinedstorage-trinkets-integration-common")
}

val refinedstorageVersion = providers.gradleProperty("refinedstorageVersion").get()
val trinketsVersion = providers.gradleProperty("trinketsVersion").get()

dependencies {
    api("com.refinedmods.refinedstorage:refinedstorage-common:${refinedstorageVersion}")
    compileOnlyApi("eu.pb4:trinkets:${trinketsVersion}")
}
