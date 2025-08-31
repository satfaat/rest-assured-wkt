plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}
rootProject.name = "rest-assured-wkt"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }

    val sharedConfigDir = rootDir.parentFile.resolve("shared-gradle-config")

    if (!sharedConfigDir.exists() || !sharedConfigDir.isDirectory) {
        throw GradleException(
            """
             Required shared configuration directory not found.
             Please ensure the 'shared-gradle-config' repository is cloned at the same level as this project.
             Expected location: ${sharedConfigDir.absolutePath}
             """.trimIndent()
        )
    }

    versionCatalogs {
        sharedConfigDir.listFiles { file ->
            file.isFile && file.name.endsWith(".versions.toml")
        }?.forEach { file ->
            val baseName = file.name.removeSuffix(".versions.toml")
            val catalogAlias = if (baseName == "libs") "libs" else "${baseName}Libs"
            create(catalogAlias) {
                from(files(sharedConfigDir.resolve(file.name)))
            }
        }
    }
}