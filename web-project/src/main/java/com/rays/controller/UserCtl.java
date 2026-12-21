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

@WebServlet("/UserCtl")
public class UserCtl extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("get");
		
		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		String id = request.getParameter("id");

		if (id != null) {
			bean = model.findByPk(Integer.parseInt(id));
			request.setAttribute("bean", bean);
		}
		
		
		
		RequestDispatcher rd = request.getRequestDispatcher("UserView.jsp");
		rd.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		
		String op = request.getParameter("operation");

		String fn = request.getParameter("firstName");
		String ln = request.getParameter("lastName");
		String lgn = request.getParameter("login");
		String pwd = request.getParameter("password");
		String dob = request.getParameter("dob");

		// System.out.println(fn + "\n" + ln + "\n" + lgn + "\n" + pwd + "\n" + dob);

		try {

			bean.setFirstName(fn);
			bean.setLastName(ln);
			bean.setLogin(lgn);
			bean.setPassword(pwd);
			bean.setDob(sdf.parse(dob));

			if (op.equals("Update")) {
				bean.setId(Integer.parseInt(request.getParameter("id")));
				model.update(bean);
			request.setAttribute("successMsg", "user updated successfully");
			} else {
				model.add(bean);
				request.setAttribute("successMsg", "user saved successfully");
			}
		} catch (Exception e) {
			request.setAttribute("errorMsg", e.getMessage());
			e.printStackTrace();
		}

		RequestDispatcher rd = request.getRequestDispatcher("UserView.jsp");
		rd.forward(request, response);

	}

}
