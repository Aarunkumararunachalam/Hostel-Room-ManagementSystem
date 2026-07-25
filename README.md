# Hostel Room Management System

A beginner-friendly CRUD web application built with:
- **Frontend**: HTML5 + CSS3 + JavaScript
- **Backend**: Java Servlet (javax.servlet)
- **Database**: MySQL via JDBC
- **Server**: Apache Tomcat 9.x

---

## Project Structure

```
hostel maneegement/
|
+-- hostel_db.sql                        <- MySQL database & table setup script
+-- build.xml                            <- Apache Ant build script
+-- README.md                            <- This file
|
+-- src/                                 <- Java source files
|   +-- com/hostel/
|       +-- db/
|       |   +-- DBConnection.java        <- JDBC connection utility
|       +-- model/
|       |   +-- Room.java                <- Room POJO (model class)
|       +-- dao/
|       |   +-- RoomDAO.java             <- CRUD database operations
|       +-- servlet/
|           +-- AddRoomServlet.java      <- POST /AddRoom
|           +-- ViewRoomsServlet.java    <- GET  /ViewRooms
|           +-- EditRoomServlet.java     <- GET/POST /EditRoom
|           +-- DeleteRoomServlet.java   <- GET  /DeleteRoom
|
+-- WebContent/                          <- Web-accessible files
    +-- index.html                       <- Main page (Add Room form)
    +-- style.css                        <- Stylesheet
    +-- WEB-INF/
        +-- web.xml                      <- Servlet deployment descriptor
        +-- lib/
            +-- mysql-connector-j-*.jar  <- YOU MUST ADD THIS (see Step 2)
```

---

## Setup Instructions

### Step 1 - Prerequisites

| Tool | Version | Download |
|------|---------|----------|
| Java JDK | 8 or higher | https://adoptium.net |
| Apache Tomcat | 9.x | https://tomcat.apache.org/download-90.cgi |
| MySQL Server | 5.7+ or 8.x | https://dev.mysql.com/downloads/mysql/ |
| MySQL Workbench (optional) | Any | https://dev.mysql.com/downloads/workbench/ |

---

### Step 2 - Download the MySQL JDBC Connector JAR

1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Select "Platform Independent" from the dropdown.
3. Download the ZIP archive.
4. Extract it and find `mysql-connector-j-8.x.x.jar`.
5. Copy that JAR into: `WebContent/WEB-INF/lib/`

---

### Step 3 - Set Up the MySQL Database

1. Open MySQL Workbench or the MySQL command-line client.
2. Run the SQL script:

```sql
source /path/to/hostel_db.sql;
```

Or paste the contents of `hostel_db.sql` directly and execute.

3. This creates:
   - Database: `hostel_db`
   - Table: `rooms`
   - 5 sample room records

4. Update credentials in `DBConnection.java` if needed:

```java
private static final String DB_USER = "root";   // your username
private static final String DB_PASS = "root";   // your password
```

---

### Step 4 - Import into Eclipse (Recommended for Beginners)

1. Open Eclipse IDE for Enterprise Java Developers.
2. Go to File > Import > Existing Projects into Workspace.
3. Browse to the `hostel maneegement` folder and click Finish.
4. Right-click the project > Build Path > Configure Build Path.
5. Add `mysql-connector-j-*.jar` and Tomcat's `servlet-api.jar` to the build path.
6. Right-click project > Run As > Run on Server.
7. Choose your Tomcat 9 installation and click Finish.

---

### Step 5 - Manual Deployment (Without Eclipse)

1. Edit `build.xml` and set the correct `tomcat.home` path.
2. Run Apache Ant:

```
ant all
```

3. This creates `build/hostel.war`.
4. Copy `hostel.war` to Tomcat's `webapps/` folder.
5. Start Tomcat:
   - Windows: `C:\apache-tomcat-9.0\bin\startup.bat`
   - Linux/Mac: `/opt/tomcat/bin/startup.sh`

---

### Step 6 - Open the Application

Open your browser and go to:

```
http://localhost:8080/hostel/
```

Note: Replace `hostel` with your WAR file name (without .war extension).

---

## Database Schema

```sql
CREATE TABLE rooms (
    room_id       INT AUTO_INCREMENT PRIMARY KEY,
    room_number   VARCHAR(10)  NOT NULL UNIQUE,
    room_type     VARCHAR(50)  NOT NULL,
    capacity      INT          NOT NULL,
    occupied_beds INT          NOT NULL DEFAULT 0,
    status        VARCHAR(20)  NOT NULL DEFAULT 'Available'
);
```

---

## Application Pages and URLs

| URL | Description |
|-----|-------------|
| http://localhost:8080/hostel/ | Home page - Add Room form |
| http://localhost:8080/hostel/ViewRooms | View all rooms in a table |
| http://localhost:8080/hostel/AddRoom | POST endpoint - insert new room |
| http://localhost:8080/hostel/EditRoom?id=X | Edit form for room with ID=X |
| http://localhost:8080/hostel/DeleteRoom?id=X | Delete room with ID=X |

---

## Features

- Add Room: Form with room number, type, capacity, occupied beds, status
- View Rooms: Responsive table with all rooms and available beds count
- Edit Room: Pre-filled form to update any room details
- Delete Room: Confirmation dialog before deletion
- Status Badges: Green for Available, Red for Full
- Success Messages: Banners shown after every CRUD operation
- Validation: Client-side (JS) and server-side (Servlet)

---

## Troubleshooting

| Problem | Solution |
|---------|----------|
| ClassNotFoundException: com.mysql.cj.jdbc.Driver | JAR not in WEB-INF/lib/. Add it. |
| Access denied for user root | Wrong DB credentials in DBConnection.java |
| Table hostel_db.rooms does not exist | Run hostel_db.sql in MySQL first |
| Tomcat shows 404 | Check WAR name matches the URL context path |
| Port 8080 in use | Change Tomcat port in conf/server.xml |

---

## Technologies Used

| Layer | Technology |
|-------|-----------|
| Presentation | HTML5, CSS3, JavaScript (Vanilla) |
| Backend | Java 8+, Java Servlet API 3.1 |
| Database | MySQL 5.7 / 8.x |
| Connectivity | JDBC (mysql-connector-j) |
| Server | Apache Tomcat 9.x |
| Build | Apache Ant (optional) |

---

Hostel Room Management System - Built for educational purposes.
