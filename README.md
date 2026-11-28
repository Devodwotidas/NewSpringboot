# NewSpringboot - Journal App starter

A small Spring Boot REST API starter configured for Java 21 and Maven.

## Requirements
- JDK 21
- Apache Maven 3.9+
- VS Code Extension Pack for Java and Spring Boot Extension Pack

## Open in VS Code
1. Extract the ZIP.
2. In VS Code, choose File → Open Folder.
3. Select the extracted `NewSpringboot` folder (the folder containing `pom.xml`).
4. Wait for Java and Maven extensions to import the project.

## Build and run
Open the terminal in the project root and run:

```bash
mvn clean test
mvn spring-boot:run
```

The first Maven run needs an internet connection to download dependencies.

## Test
- http://localhost:8080/ returns `OK - Journal App is running!`
- http://localhost:8080/health-check returns `OK`

Or run `curl -i http://localhost:8080/health-check` in another terminal.

## Structure
```text
NewSpringboot/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/dev/devodwoti/journalapp/
    │   │   ├── JournalApplication.java
    │   │   └── controller/HealthCheck.java
    │   └── resources/application.properties
    └── test/java/dev/devodwoti/journalapp/JournalApplicationTests.java
```

The main class is in the parent package; the controller is in its subpackage, so component scanning discovers it. `spring-boot-starter-test` supplies JUnit 5 and Spring Boot test support.

This uses Spring Boot 3.5.7 and Java 21 to match the Spring Boot 3.x version you were previously using.
