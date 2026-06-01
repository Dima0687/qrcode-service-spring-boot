plugins {
    java
    id("org.springframework.boot") version "4.0.6"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "de.eisner"
version = "0.0.1-SNAPSHOT"
description = "qrcode-service-spring-boot"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation ("org.springframework.boot:spring-boot-starter")
    implementation ("org.springframework.boot:spring-boot-starter-actuator")
    implementation ("org.springframework.boot:spring-boot-starter-web")
    implementation ("org.springframework.boot:spring-boot-starter-validation")

    // Source: https://mvnrepository.com/artifact/com.google.zxing/core
    implementation("com.google.zxing:core:3.5.4")
    // Source: https://mvnrepository.com/artifact/com.google.zxing/javase
    implementation("com.google.zxing:javase:3.5.4")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
