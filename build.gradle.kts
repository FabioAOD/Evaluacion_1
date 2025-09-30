plugins {
    kotlin("jvm") version "1.8.22"
    application
}

group = "com.booksmart"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

application {
    mainClass.set("MainKt")
}
