package com.contact.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.contact.dao.ContactDAO;
import com.contact.model.User;

@WebServlet("/DeleteContactServlet")
public class DeleteContactServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        User user = (User) session.getAttribute("user");
        int userId = user.getId();

        int id = Integer.parseInt(request.getParameter("id"));

        ContactDAO dao = new ContactDAO();

        dao.deleteContact(id, userId);

        response.sendRedirect(
            request.getContextPath() + "/ListContactServlet"
        );
    }
}
