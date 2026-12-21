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
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginCtl")
public class LoginCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("doGet");

		String op = request.getParameter("operation");
		System.out.println("op === " + op);

		if (op != null) {
			HttpSession session = request.getSession();
			session.invalidate();
			request.setAttribute("successMsg", "User Logout Successfully");
		}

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

		HttpSession session = request.getSession();

		if (bean != null) {
			System.out.println("Login Successful");
			// request.setAttribute("successMsg", "user registered successfully");
			// git 3 request.setAttribute("user", bean);
			session.setAttribute("user", bean);

			// session.setMaxInactiveInterval(30);
//			RequestDispatcher rd = request.getRequestDispatcher("WelcomeView.jsp");
//			rd.forward(request, response);
			response.sendRedirect("WelcomeCtl");

			return;

		} else {
			System.out.println("Invalid Login ID or Password");
			request.setAttribute("errorMsg", "user registered error");
		}

		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");

		rd.forward(request, response);

	}

}
