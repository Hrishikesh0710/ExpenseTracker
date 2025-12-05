package com.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.conn.ConnectionPool;


@WebServlet("/Register")
public class Register extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		String email = req.getParameter("email");
		String fullname = req.getParameter("fullname");

		//RequestDispatcher rd = req.getRequestDispatcher("Login.jsp");


		try {
			Connection connection = ConnectionPool.giveConnection();

			String insert = "INSERT INTO users VALUES(?,?,?,?)";

			PreparedStatement pstm = connection.prepareStatement(insert);
			pstm.setString(1, username);
			pstm.setString(2, password);
			pstm.setString(3, email);
			pstm.setString(4, fullname);

			
			int result = pstm.executeUpdate();

		
			ConnectionPool.submitConnection(connection);

			if (result > 0) {
	
				req.setAttribute("succmsg", "Registered Successfully");
				RequestDispatcher rd = req.getRequestDispatcher("Login.jsp");
				rd.forward(req, resp);
			} else {
				
				req.setAttribute("errmsg", "Failed to Register");
				RequestDispatcher rd = req.getRequestDispatcher("Register.jsp");
				rd.forward(req, resp);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			
			req.setAttribute("errmsg", "Already Registered");
			RequestDispatcher rd = req.getRequestDispatcher("Register.jsp");
			rd.forward(req, resp);
		}

	}
}