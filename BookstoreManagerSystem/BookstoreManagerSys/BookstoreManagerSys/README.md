# Bookstore Manager System

## Setup

This project has been restructured as a Maven project to handle JavaFX dependencies.

### Prerequisites
- Java JDK 21+
- Maven

### Running the Application
1. Open a terminal in this directory.
2. Run the following command:
   ```bash
   mvn clean javafx:run
   ```

## Changes Made
- Consolidate source code into `src/main/java` and `src/main/resources`.
- Created `pom.xml` to manage JavaFX and PostgreSQL dependencies.
- Fixed `SceneManager` and `LoginController` to match FXML identifiers and application logic.
