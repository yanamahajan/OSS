package com.shop.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet{
	
	protected void doPost(HttpServletRequest request , HttpServletResponse response)
	throws ServletException, IOException{
		String fullname =request.getParameter("fullname");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
		        Connection con = DriverManager.getConnection(
		            "jdbc:mysql://localhost:3306/shopping_db","root","123456");

			PreparedStatement ps = con.prepareStatement(
					"SELECT * FROM user_login WHERE email=? AND password=?"
					);
			ps.setString(1, fullname);
			ps.setString(2, email);
			ps.setString(3,password);
			
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				response.sendRedirect("dashboard.jsp");
			}else {
				response.getWriter().println("Invaid Login Credentials");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}