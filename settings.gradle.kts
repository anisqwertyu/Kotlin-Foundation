pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven {
            url = uri(
                System.getenv("ARTIFACTORY_URL")
                    ?: settings.providers.gradleProperty("artifactoryUrl").orNull
                    ?: "https://artifactory.basf.net/artifactory/apache-public/"
            )
            credentials {
                username = System.getenv("ARTIFACTORY_USER")
                    ?: settings.providers.gradleProperty("artifactoryUser").orNull
                password = System.getenv("ARTIFACTORY_PASSWORD")
                    ?: settings.providers.gradleProperty("artifactoryPassword").orNull
            }
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri(
                System.getenv("ARTIFACTORY_URL")
                    ?: settings.providers.gradleProperty("artifactoryUrl").orNull
                    ?: "https://artifactory.basf.net/artifactory/apache-public/"
            )
            credentials {
                username = System.getenv("ARTIFACTORY_USER")
                    ?: settings.providers.gradleProperty("artifactoryUser").orNull
                password = System.getenv("ARTIFACTORY_PASSWORD")
                    ?: settings.providers.gradleProperty("artifactoryPassword").orNull
            }
        }
    }
}

rootProject.name = "BASFsdk"
include(":app")
include(":sdk")