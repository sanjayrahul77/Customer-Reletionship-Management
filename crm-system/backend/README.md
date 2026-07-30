# CRM System

## Run locally

1. Install MySQL 8, Java 17, Maven, and Tomcat 10.
2. Run `database/crm.sql` in MySQL Workbench.
3. In `src/main/java/com/college/crm/util/DBConnection.java`, set your MySQL username and password.
4. Open `backend` as a Maven project, then run `mvn clean package`.
5. Deploy `target/crm-system.war` to Tomcat's `webapps` directory.
6. Browse to `http://localhost:8080/crm-system/`.

Starter login: `admin@crm.com` / `Admin@123`.

For deployment security, replace the starter plain-text seed values with BCrypt hashes. Employee passwords created from the UI are already stored as BCrypt hashes.
