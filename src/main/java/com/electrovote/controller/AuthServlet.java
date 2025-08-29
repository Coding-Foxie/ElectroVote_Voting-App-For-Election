package com.electrovote.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class AuthServlet
 */
@WebServlet({ "/login", "/logout" })
public class AuthServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	// Hard-coded admin credentials (for demo)
	private static final String ADMIN_EMAIL = "admin@electravote.com";
	private static final String ADMIN_PASSWORD = "admin123";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String path = request.getServletPath();

		if ("/logout".equals(path)) {
			HttpSession session = request.getSession(false);
			if (session != null) {
				session.invalidate();
			}
			response.sendRedirect(request.getContextPath() + "/login.jsp");
		} else {
			// Show login page
			request.getRequestDispatcher("/login.jsp").forward(request, response);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		HttpSession session = request.getSession();

		if (ADMIN_EMAIL.equals(email) && ADMIN_PASSWORD.equals(password)) {
			session.setAttribute("userRole", "admin");
			session.setAttribute("userEmail", email);
			response.sendRedirect(request.getContextPath() + "/candidates");
		} else {
			session.setAttribute("loginError", "Invaild email or password");
			response.sendRedirect(request.getContextPath() + "/login.jsp");
		}
	}

}
