# Contact Management System

A web-based Contact Management System developed using Java, JDBC, Servlets, JSP, and MySQL. This application allows users to securely register, log in, and manage their personal and business contacts. It also provides an Admin Dashboard to manage users and monitor contact information.

## 🚀 Features

### 👤 User Module
- User Registration and Login
- Secure Password Hashing
- User Dashboard
- Add New Contacts
- View All Personal Contacts
- Edit Contact Details
- Delete Contacts
- Search Contacts
- User-specific Contact Management
- Session Management and Logout

### 🛡️ Admin Module
- Admin Login
- Admin Dashboard
- View Total Registered Users
- View Active and Inactive Users
- View Contact Statistics
- Manage Registered Users
- Activate and Deactivate Users
- View All Users' Contacts
- Search Contacts Across Users

### 🔐 Security Features
- Password Hashing
- Session-based Authentication
- Role-based Authorization (Admin and User)
- Authentication Filter
- User-specific Data Access
- PreparedStatement to prevent SQL Injection
- Inactive users cannot access protected pages

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend Programming |
| JDBC | Database Connectivity |
| Servlets | Request Processing |
| JSP | Dynamic Web Pages |
| MySQL | Database Management |
| HTML5 | Page Structure |
| CSS3 | Styling |
| JavaScript | Client-side Functionality |
| Apache Tomcat 9 | Web Server |
| Eclipse IDE | Development Environment |

## 🏗️ Project Architecture

The Contact Management System follows the **MVC (Model-View-Controller) architecture** along with the DAO (Data Access Object) design pattern.

- **Model:** Represents application data using Java classes such as `User.java` and `Contact.java`.
- **View:** JSP pages display the user interface.
- **Controller:** Servlets handle user requests and application logic.
- **DAO:** Handles database operations using JDBC.
- **Utility:** Contains database connection and password utility classes.

### Application Request Flow

```text
             USER / ADMIN
                  |
                  v
               JSP Pages
              (View Layer)
                  |
                  v
               Servlets
           (Controller Layer)
                  |
                  v
              DAO Classes
               (DAO Layer)
                  |
                  v
            JDBC Connection
                  |
                  v
           MySQL Database
                  |
                  v
           Return the Result
                  |
                  v
             JSP Displays
              the Result
```

## 🔄 CRUD Operations

The Contact Management System supports four basic CRUD operations:

- **Create:** Users can add new contacts with name, phone number, and email.
- **Read:** Users can view and search their saved contacts.
- **Update:** Users can edit and update existing contact details.
- **Delete:** Users can delete contacts they no longer need.

All contact operations are performed using Java, JDBC, Servlets, JSP, and MySQL. Each user can manage only their own contacts.

## 📂 Project Structure

```text
ContactManagementSystem/
│
├── src/main/java/
│   └── com/contact/
│       │
│       ├── model/
│       │   ├── Contact.java
│       │   └── User.java
│       │
│       ├── dao/
│       │   ├── ContactDAO.java
│       │   └── UserDAO.java
│       │
│       ├── servlet/
│       │   ├── AddContactServlet.java
│       │   ├── ListContactServlet.java
│       │   ├── EditContactServlet.java
│       │   ├── UpdateContactServlet.java
│       │   ├── DeleteContactServlet.java
│       │   ├── SearchContactServlet.java
│       │   ├── RegisterServlet.java
│       │   ├── LoginServlet.java
│       │   ├── LogoutServlet.java
│       │   ├── AuthFilter.java
│       │   ├── AdminDashboardServlet.java
│       │   ├── ManageUsersServlet.java
│       │   ├── UpdateUserStatusServlet.java
│       │   └── AdminAllContactsServlet.java
│       │
│       └── util/
│           ├── DBConnection.java
│           └── PasswordUtil.java
│
├── src/main/webapp/
│   │
│   ├── css/
│   │   └── style.css
│   │
│   ├── index.jsp
│   ├── login.jsp
│   ├── register.jsp
│   ├── add-contact.jsp
│   ├── view-contacts.jsp
│   ├── edit-contact.jsp
│   ├── admin-dashboard.jsp
│   ├── manage-users.jsp
│   ├── admin-all-contacts.jsp
│   │
│   └── WEB-INF/
│       ├── lib/
│       └── web.xml
│
└── README.md
```

## 🗄️ Database Configuration

**Database Name:** `contact_db`

The application uses two main tables:

### 1. Users Table

Stores registered user information, login credentials, roles, and account status.

### 2. Contacts Table

Stores contact details and associates each contact with its owner using the `user_id` foreign key.

## ⚙️ Installation and Setup

### Prerequisites

- JDK 20
- Eclipse IDE
- Apache Tomcat 9
- MySQL Server
- MySQL Connector/J

### Step 1: Clone the Repository

```bash
git clone https://github.com/JoshithaNallagatla/ContactManagementSystem.git
```

### Step 2: Import into Eclipse

1. Open Eclipse IDE.
2. Select **File → Import**.
3. Choose **Existing Projects into Workspace**.
4. Select the cloned project folder.
5. Click Finish.

### Step 3: Configure MySQL

1. Start MySQL Server.
2. Create the `contact_db` database.
3. Configure the database URL, username, and password in `DBConnection.java`.

Example:

```java
String url = "jdbc:mysql://localhost:3306/contact_db";
String username = "root";
String password = "YOUR_PASSWORD";
```

**Important:** Replace the example credentials with your own local MySQL credentials. Never upload your actual database password to GitHub.

### Step 4: Configure Dependencies

Add the required JAR files inside:

```text
src/main/webapp/WEB-INF/lib/
```

Required dependencies:
- MySQL Connector/J
- JSTL (if used in JSP pages)

### Step 5: Run the Project

1. Configure Apache Tomcat 9 in Eclipse.
2. Right-click the project.
3. Select **Run As → Run on Server**.
4. Choose Apache Tomcat 9.
5. Open the application in your browser.

```text
http://localhost:8080/ContactManagementSystem/
```

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Java Web Application Development
- JDBC Database Connectivity
- Servlet and JSP Integration
- MVC Architecture
- DAO Design Pattern
- CRUD Operations
- MySQL Database Management
- Session Management
- Authentication and Authorization
- Role-Based Access Control
- SQL Joins and PreparedStatement
- Frontend Development using HTML and CSS

## 👩‍💻 Author

**Joshitha Nallagatla**

GitHub: [JoshithaNallagatla](https://github.com/JoshithaNallagatla)

---

⭐ If you find this project useful, feel free to explore the repository!
