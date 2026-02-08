package com.controller;

import java.io.IOException;

import com.ModelLogin.ModelLogin;
import com.eshwar.DAO.PersonDAO;
import com.eshwar.registration.RegisterModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/LoginController")
public class LoginController extends HttpServlet {

	
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("RegisterController invoked");

		// ✅ 1. Get form data
		String firstname = request.getParameter("firstname");
		String password = request.getParameter("password");
		 ModelLogin rm = new  ModelLogin();
		rm.setFirstname(firstname);
		rm.setPassword(password);
		 PersonDAO dao = new PersonDAO();
		 RegisterModel rdm = dao.verify(firstname ,  password);
		 
//		 System.out.println(rdm);
	        
	        // ✅ 4. Forward based on result
		 if (rdm != null && rdm.getFirstname().equals(firstname)) {
			    System.out.println("Login successful!");

			    // ✅ Store user details for view.jsp
			    request.setAttribute("user", rdm);

			    RequestDispatcher rd = request.getRequestDispatcher("view.jsp");
			    rd.forward(request, response);

			} else {
			    System.out.println("Login failed!");
			    RequestDispatcher rd = request.getRequestDispatcher("index1.html");
			    rd.forward(request, response);
			}

	}

}
