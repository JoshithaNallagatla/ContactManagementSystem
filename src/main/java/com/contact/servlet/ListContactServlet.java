package com.contact.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.contact.dao.ContactDAO;
import com.contact.model.Contact;
import com.contact.model.User;

@WebServlet("/ListContactServlet")
public class ListContactServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get logged-in user
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        User user = (User) session.getAttribute("user");

        int userId = user.getId();

        // Get only this user's contacts
        ContactDAO dao = new ContactDAO();

        List<Contact> contacts = dao.getAllContacts(userId);

        request.setAttribute("contacts", contacts);

        request.getRequestDispatcher("view-contacts.jsp")
               .forward(request, response);
    }
}
