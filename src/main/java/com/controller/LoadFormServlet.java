package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.AllocationDAO;

@WebServlet("/LoadForm")
public class LoadFormServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
		AllocationDAO dao=new AllocationDAO();
		request.setAttribute("employees", dao.getEmployees());
        request.setAttribute("projects", dao.getProject());
        request.getRequestDispatcher("entry.jsp").forward(request, response);
        //response.sendRedirect("entry.jsp"); not this why no nu req,url changes,slower
 	
	}
	
}