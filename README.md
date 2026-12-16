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
Before starting the app, configure a MongoDB Atlas connection:

1. In Atlas, create a database user and add your current public IP to **Network Access**. Do not use `0.0.0.0/0` for a permanent rule.
2. Copy the Java driver connection string from **Connect → Drivers**. Replace its username/password placeholders with the database user's credentials. URL-encode special characters in the password.
3. Store the complete URI (including credentials) as `MONGODB_URI` in the ignored `atlas-credentials.env` file. For example:

   ```sh
   MONGODB_URI="mongodb+srv://<username>:<password>@<cluster-host>/?retryWrites=true&w=majority"
   MONGODB_DATABASE="journaldb"
   ```

   Do not commit this file. If credentials have been shared or committed, rotate the database user's password in Atlas.
4. In the VS Code terminal, load the variables and start the application:

   ```sh
   set -a
   . ./atlas-credentials.env
   set +a
   mvn spring-boot:run
   ```

The application requires a full `MONGODB_URI`; it does not read the local MongoDB installation or automatically load `.env` files.

To run tests or build:

```bash
mvn clean test
```

The first Maven run needs an internet connection to download dependencies.

If startup reports `SSLException: Received fatal alert: internal_error` followed by a MongoDB server-selection timeout, Atlas DNS discovery succeeded but TLS negotiation with the cluster did not. Check that the current IP is allowed in Atlas **Network Access**, and that the network/firewall/VPN/proxy allows outbound TLS to Atlas on port 27017. After TLS succeeds, an incorrect username/password will instead produce an authentication error.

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
