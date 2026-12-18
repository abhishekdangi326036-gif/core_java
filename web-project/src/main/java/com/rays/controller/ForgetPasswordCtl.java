package com.rays.controller;

import java.io.IOException;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ForgetPasswordCtl")
public class ForgetPasswordCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletUtility.forward("ForgotPasswordView.jsp", request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		String login = request.getParameter("login");

		bean = model.forgotPassword(login);

		if (bean != null) {
			request.setAttribute("password", bean.getPassword());
		} else {
			request.setAttribute("errorMsg", "user not found");
		}

		ServletUtility.forward("ForgotPasswordView.jsp", request, response);

	}

}