package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.AllocationDAO;



@WebServlet("/GenerateReport")
public class GenerateReportServlet extends HttpServlet {

 
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        AllocationDAO dao = new AllocationDAO();

        request.setAttribute("reportData", dao.getReport());

        request.getRequestDispatcher("report.jsp").forward(request, response);
    }
}