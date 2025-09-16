# Online Quiz App (Java 8 + MySQL)

## Overview
Console-based Online Quiz App with:
- User registration & login (passwords hashed using BCrypt)
- Quiz questions stored in MySQL
- Results tracked and stored in MySQL

## Setup
1. Ensure Java 8 and Maven are installed.
2. Create the database and tables using the SQL file:
   - `src/main/resources/database/quiz_schema.sql`
   Use MySQL Workbench or the mysql CLI:
   ```
   mysql -u root -p < src/main/resources/database/quiz_schema.sql
   ```
3. Update DB credentials in `DatabaseConnection.java`.
4. Build:
   ```
   mvn compile
   ```
5. Run:
   ```
   mvn exec:java
   ```

## Notes
- Passwords are hashed using jBCrypt.
- Change DB URL / user / password in `DatabaseConnection.java` to match your environment.
