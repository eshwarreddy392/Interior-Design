package com.controller;

import java.io.IOException;

import com.eshwar.DAO.PersonDAO;
import com.eshwar.registration.RegisterModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterController")
public class RegisterController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("RegisterController invoked");

        // ✅ 1. Get form data
        String firstname = request.getParameter("firstname");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // ✅ 2. Create model object
        RegisterModel rm = new RegisterModel();
        rm.setFirstname(firstname);
        rm.setUsername(username);
        rm.setPassword(password);

        // ✅ 3. Insert using DAO
        PersonDAO dao = new PersonDAO();
        String status = dao.insertPerson(rm);

        // ✅ 4. Forward based on result
        if ("success".equals(status)) {
            System.out.println("Registration successful!");
            RequestDispatcher rd = request.getRequestDispatcher("login.html");
            rd.forward(request, response);
            System.out.println("starde");

        } else {
            System.out.println("Registration failed!");
            RequestDispatcher rd = request.getRequestDispatcher("index1.html");
            rd.forward(request, response);
            System.out.println("error");
        }
    }
}
