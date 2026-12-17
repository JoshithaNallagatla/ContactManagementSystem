
package com.contact.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.contact.dao.UserDAO;
import com.contact.model.User;
import com.contact.util.PasswordUtil;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAO();

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null ||
                email.trim().isEmpty() || password.isEmpty()) {

            request.setAttribute("error",
                    "Please enter email and password.");

            request.getRequestDispatcher("login.jsp")
                    .forward(request, response);
            return;
        }

        User user = userDAO.loginUser(email.trim());

        try {

            if (user != null &&
                    PasswordUtil.verifyPassword(
                            password, user.getPassword())) {

                // Check account status
                if (user.getStatus() == null ||
                        !"ACTIVE".equalsIgnoreCase(
                                user.getStatus().trim())) {

                    request.setAttribute("error",
                            "Your account is inactive. Please contact the administrator.");

                    request.getRequestDispatcher("login.jsp")
                            .forward(request, response);
                    return;
                }

                // Validate role
                String role = user.getRole();

                if (role == null ||
                        (!role.equalsIgnoreCase("ADMIN")
                        && !role.equalsIgnoreCase("USER"))) {

                    request.setAttribute("error",
                            "Invalid account role.");

                    request.getRequestDispatcher("login.jsp")
                            .forward(request, response);
                    return;
                }

                // Create session after successful validation
                HttpSession session = request.getSession();
                session.setAttribute("user", user);

                // Redirect based on role
                if (role.equalsIgnoreCase("ADMIN")) {

                    response.sendRedirect(
                            request.getContextPath()
                            + "/AdminDashboardServlet");

                } else {

                    response.sendRedirect(
                            request.getContextPath()
                            + "/index.jsp");
                }

            } else {

                request.setAttribute("error",
                        "Invalid email or password.");

                request.getRequestDispatcher("login.jsp")
                        .forward(request, response);
            }

        } catch (Exception e) {

            throw new ServletException(
                    "Unable to verify password.", e);
        }
    }
}
