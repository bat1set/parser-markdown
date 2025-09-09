plugins {
    kotlin("jvm") version "2.2.0"
}

group = "ru.dan_bat"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {

}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}