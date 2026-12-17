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

@WebServlet("/UpdateContactServlet")
public class UpdateContactServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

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

        // Receive contact details
        int id = Integer.parseInt(request.getParameter("id"));

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String contactType = request.getParameter("contactType");
        String address = request.getParameter("address");

        Contact contact = new Contact();

        contact.setId(id);
        contact.setName(name);
        contact.setPhone(phone);
        contact.setEmail(email);
        contact.setContactType(contactType);
        contact.setAddress(address);

        ContactDAO dao = new ContactDAO();

        // Update only this user's contact
        boolean result = dao.updateContact(contact, userId);

        if (result) {

            response.sendRedirect(
                request.getContextPath() + "/ListContactServlet"
            );

        } else {

            response.sendRedirect(
                request.getContextPath() + "/EditContactServlet?id=" + id
            );
        }
    }
}
