package com.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.dao.ExpenseDAO;
import com.model.Expense;

@WebServlet("/UpdateExpense")
public class UpdateExpenseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
        	HttpSession session = req.getSession(false);
            if (session == null || session.getAttribute("userId") == null) {
                resp.sendRedirect("Login.jsp");
                return;
            }

            int userId = (int) session.getAttribute("userId");

            
            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");
            double amount = Double.parseDouble(req.getParameter("amount"));
            String date = req.getParameter("date");
            String description = req.getParameter("description");

        
            Expense expense = new Expense(id, name, amount, date, description, userId);

            boolean updated = ExpenseDAO.updateExpense(expense);

            if (updated) {
                resp.sendRedirect("expenselist.jsp");
            } else {
                req.setAttribute("errmsg", "Failed to update expense!");
                req.getRequestDispatcher("updateexpense.jsp?id=" + id).forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("expenselist.jsp");
        }
    }
}
