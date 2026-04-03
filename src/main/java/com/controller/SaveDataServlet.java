package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.AllocationDAO;

@WebServlet("/SaveData")
public class SaveDataServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int empId = Integer.parseInt(request.getParameter("empId"));
		int projId = Integer.parseInt(request.getParameter("projId"));
		int hours = Integer.parseInt(request.getParameter("hours"));

		AllocationDAO dao = new AllocationDAO();
		dao.saveAllocation(empId, projId, hours);

		response.sendRedirect("LoadForm");
	}
}