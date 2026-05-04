plugins {
    kotlin("jvm") version "2.3.21"
}

group = "test.arrow.jackson"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // jackson
    implementation("tools.jackson.core:jackson-core:3.1.3")
    implementation("tools.jackson.module:jackson-module-kotlin:3.1.2")
    // arrow
    implementation("io.arrow-kt:arrow-core-jvm:2.2.2.1")
    implementation("io.arrow-kt:arrow-core-jackson:2.2.2.1")
    // test
    testImplementation("org.assertj:assertj-core:3.27.7")
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}