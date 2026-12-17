<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Login</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="auth-container">

        <h2>Welcome Back!</h2>
        <p>Login to manage your contacts</p>

        <% if ("success".equals(request.getParameter("registered"))) { %>
            <p style="color:green;">
                Registration successful! Please login.
            </p>
        <% } %>

        <p style="color:red;">
            ${error}
        </p>

        <form action="${pageContext.request.contextPath}/LoginServlet"
              method="post">

            <label>Email Address</label>
            <input type="email"
                   name="email"
                   placeholder="Enter your email"
                   required>

            <label>Password</label>
            <input type="password"
                   name="password"
                   placeholder="Enter your password"
                   required>

            <button type="submit">Login</button>

        </form>

        <p>
            Don't have an account?
            <a href="register.jsp">Register Here</a>
        </p>

    </div>

</body>
</html>
