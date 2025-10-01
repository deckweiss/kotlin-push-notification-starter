import com.vanniktech.maven.publish.SonatypeHost
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

val packageVersion = "1.4.0"

plugins {
  id("java")
  kotlin("jvm") version "1.9.20"
  id("com.vanniktech.maven.publish") version "0.28.0"
}

group = "at.deckweiss"
version = packageVersion
java.sourceCompatibility = JavaVersion.VERSION_17

repositories {
  mavenCentral()
}

dependencies {
  implementation("org.springframework.boot:spring-boot-autoconfigure:3.1.1")
  implementation("org.springframework.boot:spring-boot-configuration-processor:3.1.1")
  api("com.google.firebase:firebase-admin:9.2.0")
}

tasks.test {
  useJUnitPlatform()
}

tasks.withType<KotlinCompile> {
  kotlinOptions.jvmTarget = "17"
}

mavenPublishing {
  coordinates(
    groupId = "at.deckweiss",
    artifactId = "push-notification-starter",
    version = packageVersion
  )

  pom {
    name.set("Deckweiss Push Notification Starter")
    description.set("Library to simplify the usage of Firebase Cloud Messaging (FCM)")
    url.set("https://github.com/deckweiss/kotlin-push-notification-starter")
    inceptionYear.set("2022")

    licenses {
      license {
        name.set("The Apache License, Version 2.0")
        url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
        distribution.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
      }
    }

    developers {
      developer {
        id.set("klausbetz")
        name.set("Klaus Betz")
        url.set("https://www.deckweiss.at")
      }
    }

    scm {
      url.set("https://github.com/deckweiss/kotlin-push-notification-starter")
    }
  }

  publishToMavenCentral(SonatypeHost.CENTRAL_PORTAL)
  signAllPublications()
}
