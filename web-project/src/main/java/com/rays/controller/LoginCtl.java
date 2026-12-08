package com.rays.controller;

import java.io.IOException;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/LoginCtl")
public class LoginCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("doGet");
		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		rd.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("doPost");
		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		String login = request.getParameter("login");
		String password = request.getParameter("password");

		bean = model.authenticate(login, password);

		if (bean != null) {
			System.out.println("user login successfully");
			request.setAttribute("successMsg", "user login successfully");
		} else {
			System.out.println("invalid login or password");
			request.setAttribute("errorMsg", "Invalid login or password");
		}

		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");

		rd.forward(request, response);

	}

}
