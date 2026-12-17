
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.contact.model.User" %>

<%
    User admin = (User) session.getAttribute("user");

    if (admin == null || admin.getRole() == null ||
            !admin.getRole().equalsIgnoreCase("ADMIN")) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Map<String, Object>> contacts =
            (List<Map<String, Object>>) request.getAttribute("contacts");

    String keyword = (String) request.getAttribute("keyword");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Contacts | Contact Admin</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">
</head>

<body class="admin-all-contacts-page">
<body class="manage-users-page">

<div class="manage-users-container">

    <div class="manage-users-header">
        <h1>All User Contacts</h1>

        <a class="manage-users-back"
           href="<%=request.getContextPath()%>/AdminDashboardServlet">
            Back to Dashboard
        </a>
    </div>

    <!-- Search Form -->
    <form method="get"
          action="<%=request.getContextPath()%>/AdminAllContactsServlet"
          class="admin-contact-search">

        <input type="text"
               name="keyword"
               placeholder="Search name, phone, email or user..."
               value="<%=keyword == null ? "" : keyword%>">

        <button type="submit">Search</button>

        <a href="<%=request.getContextPath()%>/AdminAllContactsServlet">
            Clear
        </a>
    </form>

    <!-- Contacts Table -->
    <div class="manage-users-table-container">

        <table class="manage-users-table">

            <thead>
                <tr>
                    <th>ID</th>
                    <th>Contact Name</th>
                    <th>Phone</th>
                    <th>Email</th>
                    <th>Created By</th>
                </tr>
            </thead>

            <tbody>

            <% if (contacts != null && !contacts.isEmpty()) {
                for (Map<String, Object> contact : contacts) { %>

                <tr>
                    <td><%=contact.get("id")%></td>
                    <td><%=contact.get("name")%></td>
                    <td><%=contact.get("phone")%></td>
                    <td><%=contact.get("email") == null
                            ? "-" : contact.get("email")%></td>
                    <td><%=contact.get("createdBy")%></td>
                </tr>

            <%  }
               } else { %>

                <tr>
                    <td colspan="5" class="manage-users-empty">
                        No contacts found.
                    </td>
                </tr>

            <% } %>

            </tbody>
        </table>

    </div>

</div>

</body>
</html>
