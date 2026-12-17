
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.contact.model.User" %>

<%
    User admin = (User) session.getAttribute("user");

    if (admin == null || admin.getRole() == null ||
            !admin.getRole().equalsIgnoreCase("ADMIN")) {

        response.sendRedirect(
            request.getContextPath() + "/login.jsp");
        return;
    }

    List<User> users =
        (List<User>) request.getAttribute("users");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Manage Users | Contact Management</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">

</head>

<body class="manage-users-page">

<div class="manage-users-container">

    <!-- Page Header -->
    <div class="manage-users-header">

        <h1>Manage Users</h1>

        <a class="manage-users-back"
           href="<%=request.getContextPath()%>/AdminDashboardServlet">
            Back to Dashboard
        </a>

    </div>

    <!-- Success Message -->
    <% if ("updated".equals(request.getParameter("success"))) { %>

        <div class="manage-users-message">
            User account status updated successfully!
        </div>

    <% } %>

    <!-- Error Messages -->
    <% if ("self".equals(request.getParameter("error"))) { %>

        <div class="manage-users-message manage-users-error">
            You cannot deactivate your own Admin account.
        </div>

    <% } %>

    <% if ("notfound".equals(request.getParameter("error"))) { %>

        <div class="manage-users-message manage-users-error">
            User not found or account could not be updated.
        </div>

    <% } %>

    <!-- Users Table -->
    <div class="manage-users-table-container">

        <table class="manage-users-table">

            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Role</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>

            <%
                if (users != null && !users.isEmpty()) {

                    for (User u : users) {

                        String status = u.getStatus();

                        if (status == null) {
                            status = "INACTIVE";
                        }
            %>

                <tr>

                    <td><%=u.getId()%></td>

                    <td><%=u.getName()%></td>

                    <td><%=u.getEmail()%></td>

                    <td>
                        <span class="user-role">
                            <%=u.getRole()%>
                        </span>
                    </td>

                    <td>
                        <span class="user-status <%= "ACTIVE".equalsIgnoreCase(status) ? "active" : "inactive" %>">
                            <%=status%>
                        </span>
                    </td>

                    <td>

                        <% if ("USER".equalsIgnoreCase(u.getRole())) { %>

                            <form method="post"
                                  action="<%=request.getContextPath()%>/UpdateUserStatusServlet">

                                <input type="hidden"
                                       name="userId"
                                       value="<%=u.getId()%>">

                                <% if ("ACTIVE".equalsIgnoreCase(status)) { %>

                                    <input type="hidden"
                                           name="status"
                                           value="INACTIVE">

                                    <button type="submit"
                                            class="user-action-btn user-deactivate">
                                        Deactivate
                                    </button>

                                <% } else { %>

                                    <input type="hidden"
                                           name="status"
                                           value="ACTIVE">

                                    <button type="submit"
                                            class="user-action-btn user-activate">
                                        Activate
                                    </button>

                                <% } %>

                            </form>

                        <% } else { %>

                            <span>Admin Account</span>

                        <% } %>

                    </td>

                </tr>

            <%
                    }

                } else {
            %>

                <tr>
                    <td colspan="6" class="manage-users-empty">
                        No registered users found.
                    </td>
                </tr>

            <% } %>

            </tbody>

        </table>

    </div>

</div>

</body>
</html>
