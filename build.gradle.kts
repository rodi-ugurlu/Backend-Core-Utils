object Versions{
    const val MAPSTRUCT_VERSION="1.6.3"
    const val LOMBOK_VERSION="1.18.38"
    const val SWAGGER_VERSION="2.8.12"
}
plugins {
    java
    id("org.springframework.boot") version "3.5.5"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.rodiugurlu"
version = "0.0.1-SNAPSHOT"
description = "New-Backend"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

repositories {
    mavenCentral()
}
dependencies {
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.mapstruct:mapstruct:${Versions.MAPSTRUCT_VERSION}")
    implementation("org.projectlombok:lombok:${Versions.LOMBOK_VERSION}")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:${Versions.SWAGGER_VERSION}")
    compileOnly("org.projectlombok:lombok")

    annotationProcessor("org.mapstruct:mapstruct-processor:${Versions.MAPSTRUCT_VERSION}")
    annotationProcessor("org.projectlombok:lombok:${Versions.LOMBOK_VERSION}")

    runtimeOnly("org.postgresql:postgresql")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
tasks.withType<Test> {
    useJUnitPlatform()
}