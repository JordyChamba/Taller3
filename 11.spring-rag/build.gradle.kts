plugins {
    java
    id("org.springframework.boot") version "3.3.0"
}

group = "org.example"
version = "unspecified"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

extra["springAiVersion"] = "1.0.3"

dependencies {
    // Importar BOMs usando platform()
    implementation(platform("org.springframework.boot:spring-boot-dependencies:3.3.0"))
    implementation(platform("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}"))

    // Dependencias de la aplicación (sin versiones)
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.ai:spring-ai-openai-spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-actuator")

    //--readers
    implementation("org.springframework.ai:spring-ai-pdf-document-reader")
    implementation("org.springframework.ai:spring-ai-tika-document-reader")

    // Camel
    implementation("org.apache.camel.springboot:camel-spring-boot-starter:4.7.0")
    implementation("org.apache.camel.springboot:camel-file-starter:4.7.0")

    //--Embeddings
    implementation("org.springframework.ai:spring-ai-transformer-spring-boot-starter")

    //Vector Store
    implementation("org.springframework.ai:spring-ai-qdrant-spring-boot-starter")

    //--Docker
    runtimeOnly("org.springframework.boot:spring-boot-docker-compose")

    // ONNX
    implementation("com.microsoft.onnxruntime:onnxruntime:1.18.0")
}
