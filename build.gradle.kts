plugins {
    java
    id("java-library")
    id("org.openjfx.javafxplugin") version "0.1.0"
    id("maven-publish")

}

group = "es.lortter1909.pr32"
version = "1.0.0"

repositories {
    mavenCentral()
}

val junitVersion = "5.12.1"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}


javafx {
    sdk = "C:\\Java\\JavaFX-SDK-25"
    modules = listOf("javafx.controls", "javafx.fxml")
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            groupId = "es.lortter1909.pr32"
            artifactId = "carta-component"
            version = "1.0.0"
        }
    }



    repositories {
        mavenLocal()
    }
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.12.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.12.1")
    testImplementation("org.testfx:testfx-core:4.0.18")
    testImplementation("org.testfx:testfx-junit5:4.0.18")
    testImplementation("org.hamcrest:hamcrest:3.0")
}

tasks.test {
    useJUnitPlatform()

    jvmArgs(
        "--add-opens", "javafx.graphics/com.sun.javafx.application=ALL-UNNAMED",
        "--add-opens", "javafx.graphics/com.sun.javafx.scene=ALL-UNNAMED",
        "--add-opens", "javafx.graphics/com.sun.javafx.scene.traversal=ALL-UNNAMED",
        "--add-opens", "javafx.graphics/javafx.scene=ALL-UNNAMED",
        "--add-opens", "javafx.controls/com.sun.javafx.scene.control=ALL-UNNAMED",
        "--add-opens", "javafx.base/com.sun.javafx.event=ALL-UNNAMED"
    )

    testLogging {
        showStandardStreams = true
    }
}

tasks.jar {
    archiveBaseName.set("carta-component")

    exclude(
        "es/lortter1909/pr32/carta/HelloApplication.class",
        "es/lortter1909/pr32/carta/HelloController.class",
        "es/lortter1909/pr32/carta/Launcher.class",
        "es/lortter1909/pr32/carta/hello-view.fxml",
        "prueba-carta.fxml",
        "com/**"
    )
}

