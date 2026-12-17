<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.contact.model.User" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>

<%
    User admin = (User) session.getAttribute("user");

    if (admin == null || admin.getRole() == null ||
            !admin.getRole().equalsIgnoreCase("ADMIN")) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Integer totalUsers = (Integer) request.getAttribute("totalUsers");
    Integer activeUsers = (Integer) request.getAttribute("activeUsers");
    Integer inactiveUsers = (Integer) request.getAttribute("inactiveUsers");
    Integer totalContacts = (Integer) request.getAttribute("totalContacts");

    if (totalUsers == null) totalUsers = 0;
    if (activeUsers == null) activeUsers = 0;
    if (inactiveUsers == null) inactiveUsers = 0;
    if (totalContacts == null) totalContacts = 0;

    List<Map<String, Object>> userContactStats =
        (List<Map<String, Object>>) request.getAttribute("userContactStats");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard | Contact Management</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/css/style.css">
</head>

<body class="admin-dashboard-page">

    <div class="admin-sidebar">
        <h2>Contact Admin</h2>

        <a href="<%=request.getContextPath()%>/AdminDashboardServlet">
            Dashboard
        </a>

        <a href="<%=request.getContextPath()%>/ManageUsersServlet">
            Manage Users
        </a>

        <a href="<%=request.getContextPath()%>/AdminAllContactsServlet">
            View All Contacts
        </a>

        <a href="<%=request.getContextPath()%>/LogoutServlet">
            Logout
        </a>
    </div>

    <div class="admin-main">

        <div class="admin-header">
            <h1>Admin Dashboard</h1>

            <a class="admin-logout"
                href="<%=request.getContextPath()%>/LogoutServlet">
                Logout
            </a>
        </div>

        <p class="admin-welcome">
            Welcome, <strong><%=admin.getName()%></strong>!
            Manage your Contact Management System here.
        </p>

        <!-- Statistics Cards -->
        <div class="admin-cards">

            <div class="admin-card">
                <h3>Total Registered Users</h3>
                <h2><%=totalUsers%></h2>
                <p>All registered accounts</p>
            </div>

            <div class="admin-card">
                <h3>Active Users</h3>
                <h2><%=activeUsers%></h2>
                <p>Currently active accounts</p>
            </div>

            <div class="admin-card">
                <h3>Inactive Users</h3>
                <h2><%=inactiveUsers%></h2>
                <p>Deactivated accounts</p>
            </div>

            <div class="admin-card">
                <h3>Total Contacts</h3>
                <h2><%=totalContacts%></h2>
                <p>Contacts stored in the system</p>
            </div>

        </div>

        <!-- Contacts Per User -->
        <div class="admin-analytics">

            <h2>Contacts Per User</h2>
            <p>Number of contacts added by each registered user.</p>

            <div class="contact-chart">

                <%
                    if (userContactStats != null &&
                            !userContactStats.isEmpty()) {

                        for (Map<String, Object> data : userContactStats) {

                            String userName = (String) data.get("userName");
                            int count = (Integer) data.get("totalContacts");

                            int barWidth = totalContacts > 0
                                    ? (count * 100 / totalContacts) : 0;
                %>

                <div class="chart-row">

                    <div class="chart-user">
                        <%=userName%>
                    </div>

                    <div class="chart-bar-container">
                        <div class="chart-bar"
                            style="width: <%=barWidth%>%;">
                        </div>
                    </div>

                    <div class="chart-count">
                        <%=count%>
                    </div>

                </div>

                <%
                        }
                    } else {
                %>

                    <p>No user data available.</p>

                <%
                    }
                %>

            </div>
        </div>

    </div>

</body>
</html>
