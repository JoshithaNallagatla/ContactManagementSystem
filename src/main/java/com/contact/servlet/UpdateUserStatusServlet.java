package com.contact.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.contact.model.User;
import com.contact.util.DBConnection;

@WebServlet("/UpdateUserStatusServlet")
public class UpdateUserStatusServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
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

        if (admin.getRole() == null ||
                !"ADMIN".equalsIgnoreCase(admin.getRole())) {

            response.sendRedirect(
                    request.getContextPath() + "/ListContactServlet");
            return;
        }

        try {
            int userId = Integer.parseInt(
                    request.getParameter("userId"));

            String status = request.getParameter("status");

            // Admin cannot change their own account status
            if (userId == admin.getId()) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/ManageUsersServlet?error=self");
                return;
            }

            // Only ACTIVE and INACTIVE are allowed
            if (!"ACTIVE".equalsIgnoreCase(status) &&
                    !"INACTIVE".equalsIgnoreCase(status)) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid account status.");
                return;
            }

            String sql = "UPDATE users SET status = ? "
                    + "WHERE id = ? AND role = 'USER'";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, status.toUpperCase());
                ps.setInt(2, userId);

                int result = ps.executeUpdate();

                if (result == 0) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/ManageUsersServlet?error=notfound");
                    return;
                }
            }

            response.sendRedirect(
                    request.getContextPath()
                    + "/ManageUsersServlet?success=updated");

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid user ID.");

        } catch (Exception e) {

            throw new ServletException(
                    "Unable to update user status.", e);
        }
    }
}
