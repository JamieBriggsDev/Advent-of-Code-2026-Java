plugins {
    id("java")
    id("application")
}

group = "dev.jbriggs"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.14.5"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass = "dev.jbriggs.Main"
}

tasks.test {
    useJUnitPlatform()
}