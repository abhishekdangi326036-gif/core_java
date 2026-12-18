package com.rays.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UserListCtl.do")
public class UserListCtl extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		int pageNo = 1;
		int pageSize = 5;

		List<UserBean> list = null;
		try {
			list = model.search(bean, pageNo, pageSize);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		request.setAttribute("list", list);
		request.setAttribute("pageNo", pageNo);
		request.setAttribute("pageSize", pageSize);
		System.out.println("list size === > " + list.size());

		if (list.size() == 0) {
			request.setAttribute("errorMsg", "rocord not found");
		}

		ServletUtility.forward("UserListView.jsp", request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String op = request.getParameter("operation");
		String ids[]  = request.getParameterValues("ids");

		System.out.println("op == " + op);

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		int pageNo = Integer.parseInt(request.getParameter("pageNo"));
		int pageSize = 5;

		if (op.equals("previous")) {
			pageNo--;
		}

		if (op.equals("next")) {
			pageNo++;
		}

		if (op.equals("search")) {
			pageNo = 1;
			bean.setFirstName(request.getParameter("firstName"));
		}
		
		if (op.equals("delete")){
			if(ids != null && ids.length > 0) {
				for (String id : ids) {
					model.delete(Integer.parseInt(id));
				}
				request.setAttribute("succesMsg", "record deleted successfully");
			}else {
				request.setAttribute("errorMsg", "select at least one record to delete");
			}
		}

		List<UserBean> list = null;
		try {
			list = model.search(bean, pageNo, pageSize);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		request.setAttribute("list", list);
		request.setAttribute("pageNo", pageNo);
		request.setAttribute("pageSize", pageSize);
		System.out.println("list size === > " + list.size());

		if (list.size() == 0) {
			request.setAttribute("errorMsg", "rocord not found");
		}

		ServletUtility.forward("UserListView.jsp", request, response);

	}

}