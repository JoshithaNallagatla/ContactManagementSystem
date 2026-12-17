package com.contact.servlet;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.contact.dao.UserDAO;
import com.contact.model.User;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(javax.servlet.ServletRequest req,
            javax.servlet.ServletResponse res,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String path = request.getRequestURI()
                .substring(request.getContextPath().length());

        // Public pages and resources
        boolean publicResource =
                path.equals("/") ||
                path.equals("/index.jsp") ||
                path.equals("/login.jsp") ||
                path.equals("/register.jsp") ||
                path.equals("/LoginServlet") ||
                path.equals("/RegisterServlet") ||
                path.startsWith("/css/") ||
                path.startsWith("/images/");

        if (publicResource) {
            chain.doFilter(req, res);
            return;
        }

        HttpSession session = request.getSession(false);

        User user = null;

        if (session != null) {
            user = (User) session.getAttribute("user");
        }

        // Check login
        if (user == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp");
            return;
        }

        // Check latest account status in database
        UserDAO userDAO = new UserDAO();

        if (!userDAO.isUserActive(user.getId())) {
            session.invalidate();

            response.sendRedirect(
                request.getContextPath() + "/login.jsp?error=inactive");
            return;
        }

        // Admin-only pages
        boolean adminPage =

                path.equals("/AdminDashboardServlet") ||
                path.equals("/ManageUsersServlet") ||
                path.equals("/UpdateUserStatusServlet") ||
                path.equals("/AdminAllContactsServlet") ||
                path.equals("/admin-dashboard.jsp") ||
                path.equals("/manage-users.jsp") ||
                path.equals("/admin-all-contacts.jsp");
        
        if (adminPage &&
                !"ADMIN".equalsIgnoreCase(user.getRole())) {

            response.sendRedirect(
                request.getContextPath() + "/ListContactServlet");
            return;
        }

        chain.doFilter(req, res);
    }
}
