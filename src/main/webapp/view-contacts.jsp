
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Contacts</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/css/style.css">

<style>
.container {
    width: 90%;
    margin: 40px auto;
}

table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 25px;
    background: white;
}

th, td {
    padding: 13px;
    border: 1px solid #ddd;
    text-align: center;
}

th {
    background: #263859;
    color: white;
}

tr:nth-child(even) {
    background: #f4f6f9;
}

.action-btn {
    display: inline-block;
    padding: 7px 12px;
    margin: 3px;
    border-radius: 5px;
    text-decoration: none;
    color: white;
    background: #405b89;
}

.delete-btn {
    background: #dc3545;
    border: none;
    padding: 8px 12px;
    color: white;
    border-radius: 5px;
    cursor: pointer;
}

.search-box {
    display: flex;
    gap: 10px;
    margin-top: 20px;
}

.search-box input {
    flex: 1;
}

</style>
</head>

<body>

<div class="container">

    <h1>My Contacts</h1>

    <form action="${pageContext.request.contextPath}/SearchContactServlet"
          method="get" class="search-box">

        <input type="text" name="keyword"
               placeholder="Search by name, phone or email">

        <button type="submit" class="btn">Search</button>

    </form>

    <a href="add-contact.jsp" class="btn">Add New Contact</a>

    <table>

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Phone</th>
            <th>Email</th>
            <th>Type</th>
            <th>Address</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="contact" items="${contacts}">

            <tr>
                <td><c:out value="${contact.id}"/></td>
                <td><c:out value="${contact.name}"/></td>
                <td><c:out value="${contact.phone}"/></td>
                <td><c:out value="${contact.email}"/></td>
                <td><c:out value="${contact.contactType}"/></td>
                <td><c:out value="${contact.address}"/></td>

                <td>

                    <a class="action-btn"
                       href="${pageContext.request.contextPath}/EditContactServlet?id=${contact.id}">
                       Edit
                    </a>

                    <form action="${pageContext.request.contextPath}/DeleteContactServlet"
                          method="post"
                          style="display:inline;"
                          onsubmit="return confirm('Are you sure you want to delete this contact?');">

                        <input type="hidden" name="id"
                               value="${contact.id}">

                        <button type="submit" class="delete-btn">
                            Delete
                        </button>

                    </form>

                </td>
            </tr>

        </c:forEach>

        <c:if test="${empty contacts}">
            <tr>
                <td colspan="7">No contacts found.</td>
            </tr>
        </c:if>

    </table>

    <br>

    <a href="index.jsp" class="btn">Back to Home</a>

</div>

</body>
</html>
