<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Add Contact</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">

    <h1>Add New Contact</h1>

    <!-- Display error message -->
    <% if (request.getAttribute("error") != null) { %>

        <div class="error-message">
            <%= request.getAttribute("error") %>
        </div>

    <% } %>

    <form action="${pageContext.request.contextPath}/AddContactServlet"
          method="post">

        <label>Name</label>
        <input type="text" name="name"
               placeholder="Enter name" required>

        <label>Phone Number</label>
        <input type="tel" name="phone"
               placeholder="Enter phone number" required>

        <label>Email</label>
        <input type="email" name="email"
               placeholder="Enter email">

        <label>Contact Type</label>
        <select name="contactType" required>
            <option value="">Select Contact Type</option>
            <option value="Personal">Personal</option>
            <option value="Business">Business</option>
        </select>

        <label>Address</label>
        <textarea name="address"
                  placeholder="Enter address"></textarea>

        <button type="submit" class="btn">
            Save Contact
        </button>

    </form>

    <a href="${pageContext.request.contextPath}/index.jsp"
       class="btn">
        Back to Home
    </a>

</div>

</body>
</html>
