package com.contact.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.contact.dao.ContactDAO;
import com.contact.model.Contact;
import com.contact.model.User;

@WebServlet("/EditContactServlet")
public class EditContactServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Check logged-in user
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        User user = (User) session.getAttribute("user");

        int userId = user.getId();

        // Get contact ID
        int id = Integer.parseInt(request.getParameter("id"));

        ContactDAO dao = new ContactDAO();

        // Get contact only if it belongs to this user
        Contact contact = dao.getContactById(id, userId);

        if (contact != null) {

            request.setAttribute("contact", contact);

            request.getRequestDispatcher("edit-contact.jsp")
                   .forward(request, response);

        } else {

            response.sendRedirect(
                request.getContextPath() + "/ListContactServlet"
            );
        }
    }
}
