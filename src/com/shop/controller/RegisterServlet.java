package com.shop.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String fullname = request.getParameter("fullname");
    String email = request.getParameter("email");
    String password = request.getParameter("password");
       int age = Integer.parseInt(request.getParameter("age"));
    String phone = request.getParameter("phone");
    String address = request.getParameter("address");

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shopping_db","root","123456");

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO user_registration(fullname,email,password,age,phone,address) VALUES(?,?,?,?,?,?)");

        ps.setString(1, fullname);
        ps.setString(2, email);
        ps.setString(3, password);
        ps.setInt(4, age);
        ps.setString(5, phone);
        ps.setString(6, address);

        ps.executeUpdate();
        response.sendRedirect("login.jsp");

    } catch (Exception e) {
        e.printStackTrace();
        response.getWriter().print("Error : " + e);
    }
}
}