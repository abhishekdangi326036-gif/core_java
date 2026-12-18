package com.rays.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/UserRegistrationCtl")
public class UserRegistrationCtl extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("get");
		RequestDispatcher rd = request.getRequestDispatcher("UserRegistrationView.jsp");
		rd.forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	UserModel model = new UserModel();
	UserBean bean = new UserBean();

	
	String fn = request.getParameter("firstName");
	String ln = request.getParameter("lastName");
	String lgn = request.getParameter("login");
	String pwd = request.getParameter("password");
	String dob = request.getParameter("dob");
	
	
	//System.out.println(fn + "\n" + ln + "\n" + lgn + "\n" + pwd + "\n" + dob);

	
	try {

		bean.setFirstName(fn);
		bean.setLastName(ln);
		bean.setLogin(lgn);
		bean.setPassword(pwd);
		bean.setDob(sdf.parse(dob));

		model.add(bean);
		request.setAttribute("successMsg", "user registered successfully");
	} catch (Exception e) {
		request.setAttribute("errorMsg", e.getMessage());
		e.printStackTrace();
	}
	
	RequestDispatcher rd = request.getRequestDispatcher("UserRegistrationView.jsp");
	rd.forward(request, response);
	
	}

}
