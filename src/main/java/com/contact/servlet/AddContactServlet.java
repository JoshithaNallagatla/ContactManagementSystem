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

@WebServlet("/AddContactServlet")
public class AddContactServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Get logged-in user from session
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        User user = (User) session.getAttribute("user");
        int userId = user.getId();

        // Receive and clean contact details
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String contactType = request.getParameter("contactType");
        String address = request.getParameter("address");

        name = name == null ? "" : name.trim();
        phone = phone == null ? "" : phone.trim();
        email = email == null ? "" : email.trim();
        contactType = contactType == null ? "" : contactType.trim();
        address = address == null ? "" : address.trim();

        // Basic required-field validation
        if (name.isEmpty() || phone.isEmpty()) {
            request.setAttribute(
                "error", "Name and phone number are required."
            );

            request.getRequestDispatcher("/add-contact.jsp")
                   .forward(request, response);
            return;
        }

        ContactDAO dao = new ContactDAO();

        try {

            // Check duplicate phone or email for this user
            boolean duplicate = dao.isDuplicateContact(
                phone, email, userId
            );

            if (duplicate) {

                request.setAttribute(
                    "error",
                    "This contact already exists! Please check the phone number or email."
                );

                request.getRequestDispatcher("/add-contact.jsp")
                       .forward(request, response);
                return;
            }

            // Create contact only if it is not a duplicate
            Contact contact = new Contact();

            contact.setName(name);
            contact.setPhone(phone);
            contact.setEmail(email.isEmpty() ? null : email);
            contact.setContactType(contactType);
            contact.setAddress(address);

            // Save contact with logged-in user's ID
            boolean result = dao.addContact(contact, userId);

            if (result) {

                response.sendRedirect(
                    request.getContextPath() + "/ListContactServlet"
                );

            } else {

                request.setAttribute(
                    "error", "Unable to add contact. Please try again."
                );

                request.getRequestDispatcher("/add-contact.jsp")
                       .forward(request, response);
            }

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "error", "Something went wrong. Please try again."
            );

            request.getRequestDispatcher("/add-contact.jsp")
                   .forward(request, response);
        }
    }
}
