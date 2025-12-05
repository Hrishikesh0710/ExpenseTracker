package com.controller;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.conn.ConnectionPool;

@WebServlet("/Login")
public class Login extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            Connection con = ConnectionPool.giveConnection();
            String sql = "SELECT id, username FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int userId = rs.getInt("id");
                String uname = rs.getString("username");

                
                HttpSession session = req.getSession();
                session.setAttribute("userId", userId);
                session.setAttribute("username", uname);

                resp.sendRedirect("Home.jsp");

            } else {
                req.setAttribute("errmsg", "Invalid Credentials!");
                req.getRequestDispatcher("Login.jsp").forward(req, resp);
            }

            ConnectionPool.submitConnection(con);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
