# IDForge

Batch ID Card Generator System built with JSP, Servlets, JDBC, MySQL, Maven, Bootstrap, HTML, and CSS.

IDForge helps an admin paste multiple student or employee records at once and generate clean, printable ID cards with organization logo, optional person photos, generated unique IDs, and database storage.

Designed and Developed by **bytebymanas**.

## Features

- Batch ID generation from multiline input
- Input format: `Name, ID, Branch`
- Supports Student and Employee user types
- Optional college or organization logo upload
- Optional person photo uploads
- Person photos are mapped in the same order as batch input lines
- Professional ID card grid layout
- Print button for printing or saving as PDF from browser
- MySQL storage using JDBC
- Maven WAR packaging for Apache Tomcat
- Beginner-friendly code with minimum classes

## Tech Stack

| Layer | Technology |
| --- | --- |
| Backend | Java Servlet |
| View | JSP, JSTL |
| Database | MySQL |
| Database Access | JDBC |
| Build Tool | Maven |
| Server | Apache Tomcat 9 |
| UI | HTML, CSS, Bootstrap 5 |

## Project Structure

```text
IDForge/
├── pom.xml
├── README.md
├── database/
│   └── schema.sql
├── src/main/java/com/idforge/
│   ├── model/
│   │   └── Person.java
│   ├── servlet/
│   │   └── IdCardServlet.java
│   └── util/
│       └── DBUtil.java
└── src/main/webapp/
    ├── index.jsp
    ├── result.jsp
    ├── css/
    │   └── style.css
    └── WEB-INF/
        └── web.xml
```

## Database Setup

Create the database and table:

```sql
CREATE DATABASE IF NOT EXISTS idforge_db;

USE idforge_db;

CREATE TABLE IF NOT EXISTS people (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    person_id VARCHAR(50) NOT NULL,
    branch VARCHAR(100) NOT NULL,
    generated_id VARCHAR(50) NOT NULL UNIQUE,
    photo_path VARCHAR(255)
);
```

Or run the included SQL file:

```bash
mysql --protocol=tcp -h 127.0.0.1 -P 3307 -u root < database/schema.sql
```

## Configure JDBC

Update database settings in:

```text
src/main/java/com/idforge/util/DBUtil.java
```

Current local configuration:

```java
private static final String URL = "jdbc:mysql://localhost:3307/idforge_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "";
```

If your MySQL runs on the default port, use:

```java
private static final String URL = "jdbc:mysql://localhost:3306/idforge_db";
```

## Build Commands

Clean and package the project:

```bash
mvn clean package
```

Generated WAR file:

```text
target/idforge.war
```

## Run on Apache Tomcat

1. Install Java, Maven, MySQL, and Apache Tomcat 9.
2. Create the MySQL database using `database/schema.sql`.
3. Update `DBUtil.java` with your MySQL username, password, and port.
4. Build the project:

```bash
mvn clean package
```

5. Copy the WAR file into Tomcat's `webapps` folder:

```bash
cp target/idforge.war /path/to/tomcat/webapps/
```

6. Start Tomcat:

```bash
/path/to/tomcat/bin/startup.sh
```

7. Open the app:

```text
http://localhost:8080/idforge/
```

## Local Run Used During Development

This project was tested locally on Tomcat 9 at:

```text
http://localhost:8081/idforge/
```

## Sample Batch Input

```text
Manas Chhabra, 24BCS80394, CSE
Rahul Sharma, 24BCS80395, IT
Priya Verma, 24BCS80396, ECE
```

## How It Works

1. `index.jsp` displays the form.
2. The admin enters organization name, user type, batch records, logo, and optional person photos.
3. The form submits a POST request to `/generate`.
4. `IdCardServlet.java` parses each input line into name, ID, and branch.
5. The servlet generates a unique ID using the selected user type.
6. The servlet saves records into MySQL using JDBC.
7. The servlet forwards the processed list to `result.jsp`.
8. `result.jsp` displays all generated ID cards in a responsive grid.

## Viva Explanation Points

### JSP and Servlet Interaction

`index.jsp` is responsible for taking user input. When the form is submitted, the request goes to `IdCardServlet`. The servlet processes the data and forwards the result to `result.jsp`.

### Batch Processing

The textarea contains multiple lines. The servlet splits the input by line, then splits each line by comma. Every valid line creates one `Person` object.

### JDBC Connection

`DBUtil.java` creates the MySQL connection using `DriverManager`. `IdCardServlet` uses `PreparedStatement` to insert data safely into the database.

### Dynamic Rendering

The servlet stores the generated list in the request using:

```java
request.setAttribute("people", people);
```

Then `result.jsp` uses JSTL `<c:forEach>` to render one ID card for each record.

## Useful Commands

Build:

```bash
mvn clean package
```

Check database rows:

```bash
mysql --protocol=tcp -h 127.0.0.1 -P 3307 -u root -D idforge_db -e "SELECT * FROM people;"
```

Run SQL schema:

```bash
mysql --protocol=tcp -h 127.0.0.1 -P 3307 -u root < database/schema.sql
```

## Author

**bytebymanas**

GitHub: [https://github.com/bytebymanas](https://github.com/bytebymanas)
