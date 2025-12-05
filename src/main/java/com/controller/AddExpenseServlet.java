package com.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.dao.ExpenseDAO;
import com.model.Expense;

@WebServlet("/AddExpense")
public class AddExpenseServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession session = req.getSession();
		Integer userId = (Integer) session.getAttribute("userId");

		
		if (userId == null) {
			resp.sendRedirect("Login.jsp");
			return;
		}

		String name = req.getParameter("name");
		double amount = Double.parseDouble(req.getParameter("amount"));
		String date = req.getParameter("date");
		String description = req.getParameter("description");

		
		Expense expense = new Expense(name, amount, date, description, userId);

		boolean saved = ExpenseDAO.addExpense(expense, userId);

		if (saved) {
			resp.sendRedirect("expenselist.jsp");
		} else {
			req.setAttribute("errmsg", "Failed to add expense!");
			req.getRequestDispatcher("addexpense.jsp").forward(req, resp);
		}
	}
}
