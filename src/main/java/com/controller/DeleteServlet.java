package com.controller;
import java.io.IOException;

import com.eshwar.DAO.PersonDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        
        String username = request.getParameter("username");
        String newPassword = request.getParameter("password");

        PersonDAO dao = new PersonDAO();
        String status = dao.  updatePassword(username, newPassword);

        if ("success".equals(status)) {
            RequestDispatcher rd = request.getRequestDispatcher("passwordSuccess.jsp");
            rd.forward(request, response);
        } else {
            RequestDispatcher rd = request.getRequestDispatcher("forgot.html");
            rd.forward(request, response);
        }
        }
    }

