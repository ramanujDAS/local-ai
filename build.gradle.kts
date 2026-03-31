plugins {
    id("java")
}

group = "org.ai"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {




}

tasks.test {
    useJUnitPlatform()
}