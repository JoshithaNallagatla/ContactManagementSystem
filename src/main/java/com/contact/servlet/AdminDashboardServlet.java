
package com.contact.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.contact.model.User;
import com.contact.util.DBConnection;

@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("user") instanceof User)) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp");
            return;
        }

        User admin = (User) session.getAttribute("user");

        if (!"ADMIN".equalsIgnoreCase(admin.getRole())) {
            response.sendRedirect(
                request.getContextPath() + "/ListContactServlet");
            return;
        }

        int totalUsers = 0;
        int activeUsers = 0;
        int inactiveUsers = 0;
        int totalContacts = 0;

        List<Map<String, Object>> userContactStats =
                new ArrayList<Map<String, Object>>();

        try (Connection con = DBConnection.getConnection()) {

            // Total registered users
        	String sql1 =
        		    "SELECT COUNT(*) FROM users WHERE role = 'USER'";

            try (PreparedStatement ps = con.prepareStatement(sql1);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    totalUsers = rs.getInt(1);
                }
            }

            // Active users
            String sql2 =
            	    "SELECT COUNT(*) FROM users "
            	  + "WHERE role = 'USER' AND status = 'ACTIVE'";

            try (PreparedStatement ps = con.prepareStatement(sql2);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    activeUsers = rs.getInt(1);
                }
            }

            // Inactive users
            String sql3 =
            	    "SELECT COUNT(*) FROM users "
            	  + "WHERE role = 'USER' AND status = 'INACTIVE'";

            try (PreparedStatement ps = con.prepareStatement(sql3);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    inactiveUsers = rs.getInt(1);
                }
            }

            // Total contacts
            String sql4 = "SELECT COUNT(*) FROM contacts";

            try (PreparedStatement ps = con.prepareStatement(sql4);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    totalContacts = rs.getInt(1);
                }
            }

            // Contacts per user
            String sql5 =
                    "SELECT u.id, u.name, COUNT(c.id) AS total_contacts "
                  + "FROM users u "
                  + "LEFT JOIN contacts c ON u.id = c.user_id "
                  + "WHERE u.role = 'USER' "
                  + "GROUP BY u.id, u.name "
                  + "ORDER BY total_contacts DESC";

            try (PreparedStatement ps = con.prepareStatement(sql5);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Map<String, Object> data =
                            new HashMap<String, Object>();

                    data.put("userName", rs.getString("name"));
                    data.put("totalContacts",
                            rs.getInt("total_contacts"));

                    userContactStats.add(data);
                }
            }

            request.setAttribute("totalUsers", totalUsers);
            request.setAttribute("activeUsers", activeUsers);
            request.setAttribute("inactiveUsers", inactiveUsers);
            request.setAttribute("totalContacts", totalContacts);
            request.setAttribute("userContactStats", userContactStats);

            request.getRequestDispatcher("/admin-dashboard.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                    "Unable to load admin dashboard analytics.", e);
        }
    }
}
