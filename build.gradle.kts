import org.gradle.api.tasks.javadoc.Javadoc

plugins {
    id("java")
}

group = "com.jonathanhuque.tema6JavaDoc"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation("net.datafaker:datafaker:2.2.2")
}

tasks.test {
    useJUnitPlatform()
}

tasks.named<Javadoc>("javadoc") {
    destinationDir = file("build/docs/javadoc")
    options.encoding = "UTF-8"
}