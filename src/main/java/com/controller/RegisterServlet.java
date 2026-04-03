package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.dao.UserDAO;

@WebServlet("/Register")
public class RegisterServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String username = request.getParameter("username");
		String password = request.getParameter("password");

		UserDAO dao = new UserDAO();

		if (dao.userExists(username)) {
			request.setAttribute("error", "Username already exists!");
			request.getRequestDispatcher("register.jsp").forward(request, response);

		} else {
			boolean status = dao.saveUser(username, password);

			if (status) {
				response.sendRedirect("login.jsp?msg=success");
			} else {
				request.setAttribute("error", "Registration Failed!");
				request.getRequestDispatcher("register.jsp").forward(request, response);
			}
		}
	}
}