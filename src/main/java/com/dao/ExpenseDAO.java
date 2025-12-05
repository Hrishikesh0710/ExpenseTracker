package com.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.conn.ConnectionPool;
import com.model.Expense;

public class ExpenseDAO {

    
	public static boolean addExpense(Expense expense, int userId) {
	    try {
	        Connection conn = ConnectionPool.giveConnection();

	        String sql = "INSERT INTO expenses(name, amount, date, description, user_id) VALUES (?, ?, ?, ?, ?)";
	        PreparedStatement ps = conn.prepareStatement(sql);

	        ps.setString(1, expense.getName());
	        ps.setDouble(2, expense.getAmount());
	        ps.setDate(3, java.sql.Date.valueOf(expense.getDate()));
	        ps.setString(4, expense.getDescription());
	        ps.setInt(5, userId);

	        int row = ps.executeUpdate();

	        ps.close();
	        ConnectionPool.submitConnection(conn);

	        return row > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}


   
    public static List<Expense> getAllExpenses(int userId) {

        List<Expense> list = new ArrayList<>();

        try {
            Connection conn = ConnectionPool.giveConnection();

            String sql = "SELECT id, name, amount, date, description, user_id FROM expenses WHERE user_id = ? ORDER BY id DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);  

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Expense e = new Expense(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("amount"),
                    rs.getDate("date").toString(),
                    rs.getString("description"),
                    rs.getInt("user_id")
                );
                list.add(e);
            }

            rs.close();
            ps.close();
            ConnectionPool.submitConnection(conn);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


   
    public static Expense getExpenseById(int id) {

        Expense e = null;

        try {
            Connection conn = ConnectionPool.giveConnection();

            String sql = "SELECT id, name, amount, date, description, user_id FROM expenses WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                e = new Expense(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("amount"),
                    rs.getDate("date").toString(),
                    rs.getString("description"),
                    rs.getInt("user_id")
                );
            }

            rs.close();
            ps.close();
            ConnectionPool.submitConnection(conn);

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return e;
    }


    
    public static boolean updateExpense(Expense expense) {

        try {
            Connection conn = ConnectionPool.giveConnection();

            String sql = "UPDATE expenses SET name=?, amount=?, date=?, description=? WHERE id=? AND user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, expense.getName());
            ps.setDouble(2, expense.getAmount());
            ps.setDate(3, java.sql.Date.valueOf(expense.getDate()));
            ps.setString(4, expense.getDescription());
            ps.setInt(5, expense.getId());
            ps.setInt(6, expense.getUserId());  

            int row = ps.executeUpdate();

            ps.close();
            ConnectionPool.submitConnection(conn);

            return row > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}
