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

@WebServlet("/AdminAllContactsServlet")
public class AdminAllContactsServlet extends HttpServlet {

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

        List<Map<String, Object>> contacts =
                new ArrayList<Map<String, Object>>();

        String keyword = request.getParameter("keyword");

        String sql = "SELECT c.id, c.name, c.phone, c.email, "
                   + "u.name AS created_by "
                   + "FROM contacts c "
                   + "INNER JOIN users u ON c.user_id = u.id ";

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql += "WHERE c.name LIKE ? "
                 + "OR c.phone LIKE ? "
                 + "OR c.email LIKE ? "
                 + "OR u.name LIKE ? ";
        }

        sql += "ORDER BY c.id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (keyword != null && !keyword.trim().isEmpty()) {
                String search = "%" + keyword.trim() + "%";

                ps.setString(1, search);
                ps.setString(2, search);
                ps.setString(3, search);
                ps.setString(4, search);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Map<String, Object> contact =
                            new HashMap<String, Object>();

                    contact.put("id", rs.getInt("id"));
                    contact.put("name", rs.getString("name"));
                    contact.put("phone", rs.getString("phone"));
                    contact.put("email", rs.getString("email"));
                    contact.put("createdBy",
                            rs.getString("created_by"));

                    contacts.add(contact);
                }
            }

            request.setAttribute("contacts", contacts);
            request.setAttribute("keyword", keyword);

            request.getRequestDispatcher(
                "/admin-all-contacts.jsp")
                .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                "Unable to retrieve all contacts.", e);
        }
    }
}
