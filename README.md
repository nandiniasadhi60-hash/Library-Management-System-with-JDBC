
# Library Management System with JDBC

## Project Description

The Library Management System is a Java-based application
developed using JDBC and MySQL.

It helps manage library books, members, and borrowing
activities through a simple menu-driven interface.

The system allows users to add, view, search, update,
and delete books. It also supports member registration,
book borrowing, and book returning.

## Features

- Add new books
- View all books
- Search books
- Update book details
- Delete books
- Register library members
- Borrow books
- Return books
- Store data in MySQL database
- Manage database operations using JDBC

## Technologies Used

- Java
- JDBC
- MySQL
- Maven
- VS Code
- MySQL Workbench

## Project Folder Structure

```text
LibraryManagementSystem/
├── pom.xml
├── README.md
├── .gitignore
├── database/
│   └── library.sql
└── src/
    └── main/
        └── java/
            └── com/
                └── library/
                    ├── Main.java
                    ├── DBConnection.java
                    ├── Book.java
                    ├── BookDAO.java
                    ├── Member.java
                    ├── MemberDAO.java
                    └── LibraryService.java
```

## Database Setup

1. Open MySQL Workbench.
2. Connect to your MySQL server.
3. Open the `database/library.sql` file.
4. Execute the SQL script.
5. The database `library_db` and required tables will be created.

The database contains the following tables:

- `books`
- `members`
- `borrow_records`

## Database Configuration

Open `DBConnection.java`.

Update the MySQL username and password:

```java
private static final String USER = "root";
private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";
```

Replace `YOUR_MYSQL_PASSWORD` with your actual MySQL password.

## How to Run the Project

### Step 1: Install Requirements

Install the following tools:

- Java JDK 17 or newer
- Apache Maven
- MySQL Server
- MySQL Workbench
- Visual Studio Code

### Step 2: Open the Project

Open the `LibraryManagementSystem` folder in VS Code.

### Step 3: Open the Terminal

In VS Code, select:

Terminal → New Terminal

Make sure the terminal is inside the project folder.

### Step 4: Compile the Project

```bash
mvn clean compile
```

### Step 5: Run the Application

```bash
mvn exec:java
```

## Sample Menu

```text
===== Library Management System =====

1. Add Book
2. View All Books
3. Search Book
4. Update Book
5. Delete Book
6. Add Member
7. Borrow Book
8. Return Book
9. Exit

Enter your choice:
```

## Learning Outcomes

- Understand Java object-oriented programming
- Learn JDBC database connectivity
- Perform CRUD operations
- Use MySQL database tables
- Work with PreparedStatement and ResultSet
- Understand database transactions
- Build a menu-driven Java application

## Author

Student Project

## Project Level

Level 3 - Advanced

## License

This project is created for educational and internship purposes.
