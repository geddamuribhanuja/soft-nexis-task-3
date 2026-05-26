package com.contactmanager.servlet;

import com.contactmanager.dao.ContactDAOImpl;
import com.contactmanager.model.Contact;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/contacts")
public class ContactServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String keyword =
                request.getParameter("keyword");

        ContactDAOImpl dao =
                new ContactDAOImpl();

        List<Contact> contacts;

        if (keyword != null && !keyword.isEmpty()) {

            contacts =
                    dao.searchContacts(keyword);

        } else {

            contacts =
                    dao.getAllContacts();
        }

        request.setAttribute("contacts", contacts);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/views/contact-list.jsp");

        dispatcher.forward(request, response);
    }
}