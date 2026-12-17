<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Registration</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="auth-container">

        <h2>Create Your Account</h2>
        <p>Register to manage your contacts</p>

        <p style="color:red;">
            ${error}
        </p>

        <form action="${pageContext.request.contextPath}/RegisterServlet"
              method="post">

            <label>Full Name</label>
            <input type="text" name="name"
                   placeholder="Enter your full name" required>

            <label>Email Address</label>
            <input type="email" name="email"
                   placeholder="Enter your email" required>

            <label>Password</label>
            <input type="password" name="password"
                   placeholder="Enter password"
                   minlength="8" required>

            <label>Confirm Password</label>
            <input type="password" name="confirmPassword"
                   placeholder="Confirm password"
                   minlength="8" required>

            <button type="submit">Register</button>

        </form>

        <p>
            Already have an account?
            <a href="login.jsp">Login Here</a>
        </p>

    </div>

</body>
</html>
