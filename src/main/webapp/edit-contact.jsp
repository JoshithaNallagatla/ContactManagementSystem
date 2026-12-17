<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Contact</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">

    <h1>Edit Contact</h1>

    <form action="${pageContext.request.contextPath}/UpdateContactServlet"
          method="post">

        <input type="hidden" name="id" value="${contact.id}">

        <label>Name</label>
        <input type="text" name="name"
               value="<c:out value='${contact.name}'/>" required>

        <label>Phone Number</label>
        <input type="tel" name="phone"
               value="<c:out value='${contact.phone}'/>" required>

        <label>Email</label>
        <input type="email" name="email"
               value="<c:out value='${contact.email}'/>">

        <label>Contact Type</label>
        <select name="contactType" required>
            <option value="Personal"
                ${contact.contactType == 'Personal' ? 'selected' : ''}>
                Personal
            </option>

            <option value="Business"
                ${contact.contactType == 'Business' ? 'selected' : ''}>
                Business
            </option>
        </select>

        <label>Address</label>
        <textarea name="address"><c:out value="${contact.address}"/></textarea>

        <button type="submit" class="btn">Update Contact</button>

    </form>

    <a href="${pageContext.request.contextPath}/ListContactServlet"
       class="btn">Back to Contacts</a>

</div>

</body>
</html>
