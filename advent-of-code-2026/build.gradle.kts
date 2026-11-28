plugins {
    kotlin("jvm") version "2.4.21"
}

group = "com.tigcal.projects.adventofcode"
version = "2026.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}