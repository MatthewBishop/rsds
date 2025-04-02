plugins {
    id("java")
    application
}

group = "dev.openrune"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // https://mvnrepository.com/artifact/com.displee/rs-cache-library
    implementation("com.displee:rs-cache-library:7.1.7")

    // https://mvnrepository.com/artifact/com.displee/disio
    implementation("com.displee:disio:2.2")

    testImplementation("org.junit.jupiter:junit-jupiter-api:5.8.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.8.1")

    implementation("io.github.openrune:buffer:1.0.0")

}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}

application {
    mainClass.set("dev.openrune.rsds.GUI")
}