plugins {
    id("net.fabricmc.fabric-loom") version "1.19-SNAPSHOT"
    id("maven-publish")
    id("com.modrinth.minotaur") version "2.+"
}

version = "${property("mod.version")}+${sc.current.version}"
group = property("maven_group").toString()
base.archivesName = property("mod.id").toString()

val minecraftVersion = property("deps.minecraft").toString()
val modVersion = property("mod.version").toString()
val loaderVersion = property("deps.loader").toString()
val minecraftVersions: List<String> = (findProperty("modrinth.versions") as String?)
    ?.split(",")
    ?.map { it.trim() }
    ?: listOf(minecraftVersion)

val publishVersions = (findProperty("publishVersions") as String?)
    ?.split(",")
    ?.map { it.trim() }
    ?: listOf()


repositories {
    maven {
        name = "Terraformers"
        url = uri("https://maven.terraformersmc.com/")
    }
}

modrinth {
    token.set(providers.environmentVariable("MODRINTH_TOKEN")
        .orElse(providers.gradleProperty("modrinthToken")))
    projectId.set("sizer")
    versionNumber.set("$modVersion+${sc.current.parsed.value}")
    versionType.set(property("releaseType").toString())
    uploadFile.set(tasks.jar)
    gameVersions.set(minecraftVersions)
    loaders.add("fabric")
    rootProject.file("CHANGELOG.md").takeIf { it.exists() }?.let { changelog.set(it.readText()) }

    dependencies {
        required.project("fabric-api")
        optional.project("modmenu")
    }
}

tasks.named("modrinth") {
    onlyIf { publishVersions.contains(sc.current.parsed.value.toString())}
}

dependencies {
    minecraft("com.mojang:minecraft:${property("deps.minecraft")}")
    implementation("net.fabricmc:fabric-loader:${property("deps.loader")}")

    implementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric_api")}")
    include(implementation("com.moulberry:lattice:2.3.0")!!)
    implementation("com.terraformersmc:modmenu:${property("deps.modmenu")}")
}

tasks.named<ProcessResources>("processResources") {
    inputs.property("version", modVersion)
    inputs.property("minecraft_version", minecraftVersion)
    inputs.property("loader_version", loaderVersion)
    filteringCharset = "UTF-8"

    filesMatching("fabric.mod.json") {
        expand(
            "version" to modVersion,
            "minecraft_version" to minecraftVersion,
            "loader_version" to loaderVersion
        )
    }
}

tasks.register("runOneByOne") {
    group = "fabric"
    description = "Runs all configured versions one by one for testing"
    dependsOn("runClient")
}

val targetJavaVersion = 25
tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    if (targetJavaVersion >= 10 || JavaVersion.current().isJava10Compatible) {
        options.release.set(targetJavaVersion)
    }
}

java {
    val javaVersion = JavaVersion.toVersion(targetJavaVersion)
    withSourcesJar()
    sourceCompatibility = javaVersion
    targetCompatibility = javaVersion
}

tasks.named<Jar>("jar") {
    from("LICENSE") {
        rename { "${it}_${project.base.archivesName.get()}" }
    }
}