plugins {
    id("java")
    id("application")
}

application {
    mainClass.set("com.programacion.taller3.EmbeddingTest")
}

group = "com.programacion.avanzada"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    
    implementation("com.knuddels:jtokkit:1.1.0")
    implementation("ai.djl:api:0.36.0")
    implementation("ai.djl.pytorch:pytorch-engine:0.36.0")
    implementation("ai.djl.pytorch:pytorch-native-cpu:2.7.1:win-x86_64")
    implementation("dev.langchain4j:langchain4j:1.12.2")
    implementation("dev.langchain4j:langchain4j-embeddings-all-minilm-l6-v2-q:1.12.2-beta22")
}

tasks.test {
    useJUnitPlatform()
}

/*
* minikube stop
* minikube delete --all
*
* git config --global user.name
* git config --global user.email
* 5505589245
*               12.
* Primer se debe levantar el docker-compose y despues la application
* Tasks → application → doble click en bootRun
*               Intefaz
* http://localhost:8090/
* en este debemos pregunar la hora
*
*               13.
*       abrir la inerfaz por cmd
* npx @modelcontextprotocol/inspector@0.22.0
* Trasnport type: STDIO
* Command: java
* Arguments -jar "C:\Users\fing.labcom\Music\Taller3\13.spring-mcp-server-stdio\build\libs\13.spring-mcp-server-stdio.jar"
*
* *               14
*       abrir la inerfaz por cmd
* npx @modelcontextprotocol/inspector@0.22.0
* Trasnport type: Streabmle HTTP
* url: http://localhost:3001/mcp
* conectio type:
* via proxy
* Arguments -jar "C:\Users\fing.labcom\Music\Taller3\13.spring-mcp-server-stdio\build\libs\13.spring-mcp-server-stdio.jar"
*
*
* */