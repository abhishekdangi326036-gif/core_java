package com.rays.controller;

import java.io.IOException;

import com.rays.bean.MarksheetBean;
import com.rays.model.MarksheetModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MarksheetCtl")
public class MarksheetCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("get");

		RequestDispatcher rd = request.getRequestDispatcher("Marksheet.jsp");
		rd.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		MarksheetModel model = new MarksheetModel();
		MarksheetBean bean = new MarksheetBean();

		String rollNo = request.getParameter("rollNo");
		String name = request.getParameter("name");
		String phy = request.getParameter("physics");
		String che = request.getParameter("chemestry");
		String maths = request.getParameter("maths");
		
		

		try {

			bean.setRoll_no(Integer.parseInt(rollNo));
			bean.setName(name);
			bean.setPhysics(Integer.parseInt(phy));
			bean.setChemistry(Integer.parseInt(che));
			bean.setMaths(Integer.parseInt(maths));

			model.add(bean);
			System.out.println("Roll No = " + rollNo);
			System.out.println("Physics = " + phy);
			System.out.println("Chemistry = " + che);
			System.out.println("Maths = " + maths);
			System.out.println("Name = " + name);
			
			request.setAttribute("successMsg", "user data add successfully");
		} catch (Exception e) {
			request.setAttribute("errorMsg", e.getMessage());
			e.printStackTrace();
		}
	

		RequestDispatcher rd = request.getRequestDispatcher("Marksheet.jsp");
		rd.forward(request, response);

	}

}
