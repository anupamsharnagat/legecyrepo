# J-Stock & Invoice System 📦

A legacy Java Web Monolith built with **Java 8**, **JSP**, **HttpServlet**, and **H2 Database**. This application features tight coupling between the invoicing system and inventory levels to maintain real-time stock counts.

## 🛠️ Technology Stack
- **Language**: Java 8
- **Servlet Container**: Apache Tomcat 9
- **Build Tool**: Maven
- **Database**: H2 (In-Memory)
- **UI**: JSP with standard Form POST actions (no REST/SPA)

## 🚀 How to Run

### Prerequisites
1. **Java 8**: Ensure `JAVA_HOME` points to a JDK 8 installation.
2. **Maven**: Maven 3.x is required.

### Step-by-Step Execution
1.  **Set Environment Variables** (In your terminal session):
    ```powershell
    $env:JAVA_HOME = "E:\rnd\demo\legecyjinv\jdk8u402-b06"
    $env:PATH = "E:\rnd\demo\legecyjinv\apache-maven-3.9.6\bin;" + $env:PATH
    ```

2.  **Build and Start the Server**:
    ```powershell
    mvn clean package cargo:run
    ```

3.  **Access the Application**:
    Open your browser to: [http://localhost:8080/legecyjinv](http://localhost:8080/legecyjinv)

## 📋 Features
- **Inventory Management**: List, add, and monitor stock levels.
- **Invoice Generation**: Create multi-item invoices for customers.
- **Stock Automation**: Invoices automatically deduct quantities from the product table via tight coupling in `InvoiceServlet`.
- **History**: View a log of all generated invoices.

## 🏗️ Project Structure
- `/src/main/java/com/jstock/servlet`: Core business logic (Legacy Servlets).
- `/src/main/java/com/jstock/db`: Database connection and initialization.
- `/src/main/webapp/views`: JSP files for the UI.
- `/pom.xml`: Project dependencies and Tomcat configuration.
