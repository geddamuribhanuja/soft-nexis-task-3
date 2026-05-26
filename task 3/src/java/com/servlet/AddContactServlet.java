package com.contactmanager.servlet;

import com.contactmanager.dao.ContactDAOImpl;
import com.contactmanager.model.Contact;
import com.contactmanager.util.ValidationUtil;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/contacts/add")
public class AddContactServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/views/contact-form.jsp");

        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        boolean error = false;

        if (!ValidationUtil.isValidName(name)) {
            request.setAttribute("nameError", "Invalid Name");
            error = true;
        }

        if (!ValidationUtil.isValidEmail(email)) {
            request.setAttribute("emailError", "Invalid Email");
            error = true;
        }

        if (!ValidationUtil.isValidPhone(phone)) {
            request.setAttribute("phoneError", "Invalid Phone");
            error = true;
        }

        if (error) {

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("/views/contact-form.jsp");

            dispatcher.forward(request, response);

            return;
        }

        Contact contact =
                new Contact(0, name, email, phone);

        ContactDAOImpl dao =
                new ContactDAOImpl();

        dao.addContact(contact);

        response.sendRedirect(
                request.getContextPath() + "/contacts"
        );
    }
}