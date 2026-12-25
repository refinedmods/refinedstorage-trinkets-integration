plugins {
    id("com.refinedmods.refinedarchitect.fabric")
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
        name = "ModMenu"
        url = uri("https://maven.terraformersmc.com/")
    }
    maven {
        name = "Cloth Config"
        url = uri("https://maven.shedaniel.me/")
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
    modId = "refinedstorage_trinkets_integration"
    fabric()
    publishing {
        maven = true
        curseForge = "1230748"
        curseForgeRequiredDependencies = listOf("fabric-api", "refined-storage", "trinkets-updated")
        modrinth = "EkNHO3Uw"
        modrinthRequiredDependencies = listOf("fabric-api", "refined-storage", "trinkets-updated")
    }
}

base {
    archivesName.set("refinedstorage-trinkets-integration-fabric")
}

val refinedstorageVersion = providers.gradleProperty("refinedstorageVersion").get()
val trinketsVersion = providers.gradleProperty("trinketsVersion").get()

val commonJava = configurations.named("commonJava")
val commonResources = configurations.named("commonResources")

dependencies {
    compileOnly(project(":refinedstorage-trinkets-integration-common"))
    commonJava(project(path = ":refinedstorage-trinkets-integration-common", configuration = "commonJava"))
    commonResources(project(path = ":refinedstorage-trinkets-integration-common", configuration = "commonResources"))
    api("com.refinedmods.refinedstorage:refinedstorage-fabric:${refinedstorageVersion}")
    api("eu.pb4:trinkets:${trinketsVersion}")
}
