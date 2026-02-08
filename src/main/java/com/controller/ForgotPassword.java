package com.controller;

import java.io.IOException;

import com.eshwar.DAO.PersonDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/forgotpassword")
public class ForgotPassword extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = -6542946743186007128L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String newPassword = request.getParameter("password");

        PersonDAO dao = new PersonDAO();
        String status = dao.  updatePassword(username, newPassword);

        if ("success".equals(status)) {
            RequestDispatcher rd = request.getRequestDispatcher("login.html");
            rd.forward(request, response);
        } else {
            RequestDispatcher rd = request.getRequestDispatcher("index1.html");
            rd.forward(request, response);
        }
    }
}
