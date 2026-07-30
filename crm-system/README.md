# Customer Relationship Management (CRM) System

A Java Web Application (JSP + Servlets + JDBC + MySQL + Bootstrap 5) for managing customer records, product inventories, sales operations, complaints, employee access, and analytical reporting.

---

## 📁 Project Architecture

The project is cleanly structured into separate **Frontend** and **Backend** directories:

```
crm-system/
├── pom.xml                 # Root Maven build file combining frontend & backend
├── README.md               # Main project documentation & execution guide
├── .gitignore              # Ignored files for version control
│
├── frontend/               # User Interface & Web Resources
│   ├── css/
│   │   └── style.css       # Custom styles
│   ├── js/
│   │   └── app.js          # Client-side JavaScript
│   ├── WEB-INF/
│   │   ├── web.xml         # Web application deployment descriptor
│   │   └── jspf/           # Reusable JSP header, navbar, & footer fragments
│   └── *.jsp               # JSP view pages (login, dashboard, customers, etc.)
│
└── backend/                # Server-Side Business Logic & Data Layer
    ├── pom.xml             # Backend sub-module POM
    ├── database/
    │   └── crm.sql         # Database schema & sample data
    ├── docs/
    │   └── PROJECT_DOCUMENTATION.md
    └── src/
        └── main/
            └── java/       # Java Servlets, DAOs, Models, and Utilities
```

---

## 🛠️ Prerequisites

Before running the application, make sure you have the following installed:

- **JDK 17** or later
- **Apache Maven 3.8+**
- **MySQL Server 8.0+**
- **Apache Tomcat 10.1+** (supporting Jakarta Servlet 6.0)

---

## 🚀 How to Run locally

### 1. Initialize the Database
1. Open MySQL Workbench or your favorite SQL client.
2. Execute the database script located at [`backend/database/crm.sql`](backend/database/crm.sql).
3. This creates the `crm_db` database, table structures, and seeds initial data.

### 2. Configure Database Connection
Update your database credentials in [`backend/src/main/java/com/college/crm/util/DBConnection.java`](backend/src/main/java/com/college/crm/util/DBConnection.java):
```java
private static final String URL = "jdbc:mysql://localhost:3306/crm_db?useSSL=false&allowPublicKeyRetrieval=true";
private static final String USER = "root";
private static final String PASS = "sanjaysqlpass";
```

### 3. Build the Application
Open a terminal in the root `crm-system/` directory and run:
```bash
mvn clean package
```
This compiles the Java backend and packages the web application into `target/crm-system.war`.

### 4. Deploy to Apache Tomcat 10
1. Copy the compiled WAR file from `target/crm-system.war` into Tomcat's `webapps/` directory:
   - **Windows:** `C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\`
   - **Linux/macOS:** `/opt/tomcat/webapps/`
2. Ensure your MySQL JDBC driver is available in Tomcat's `lib/` directory if required, or bundled in the WAR.
3. Start the Tomcat server.

### 5. Access the Web Application
Open your browser and navigate to:
```
http://localhost:8080/crm-system/
```

---

## 🔑 Starter Credentials

| Role | Email | Password |
| :--- | :--- | :--- |
| **Administrator** | `admin@crm.com` | `Admin@123` |
| **Employee** | `john@crm.com` | `Password@123` |

---

## 🛡️ Features

- **Authentication & Security:** Role-based access control (Admin vs. Employee) with session management and BCrypt password hashing.
- **Customer Management:** Full CRUD operations for customer records with instant search.
- **Product Inventory:** Inventory tracking and stock management.
- **Sales Processing:** Stock-aware sales creation executed inside database transactions.
- **Complaint Tracking:** Support ticket submission and status tracking.
- **Reports & Dashboard:** Real-time summary counts and operational metrics.
