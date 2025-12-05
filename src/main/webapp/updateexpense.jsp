<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.dao.ExpenseDAO" %>
<%@ page import="com.model.Expense" %>

<%
    int id = Integer.parseInt(request.getParameter("id"));
    Expense e = ExpenseDAO.getExpenseById(id);
    request.setAttribute("exp", e);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Expense</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 0;

           
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            width: 420px;
            background: #fff;
            padding: 35px;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.12);
            margin: auto;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }

        label {
            font-weight: bold;
            display: block;
            margin-top: 12px;
            margin-bottom: 6px;
        }

        input, textarea {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 15px;
            box-sizing: border-box;
        }

        textarea {
            height: 90px;
        }

        button {
            width: 100%;
            background-color: #4CAF50;
            color: white;
            padding: 12px;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            margin-top: 20px;
            cursor: pointer;
        }

        button:hover {
            background-color: #45a049;
        }

    </style>
</head>
<body>

    <div class="container">

        <h2>Update Expense</h2>

        <form action="UpdateExpense" method="post">

            <input type="hidden" name="id" value="${exp.id}">

            <label>Name</label>
            <input type="text" name="name" value="${exp.name}" required>

            <label>Amount</label>
            <input type="number" name="amount" value="${exp.amount}" required>

            <label>Date</label>
            <input type="date" name="date" value="${exp.date}" required>

            <label>Description</label>
            <textarea name="description">${exp.description}</textarea>

            <button type="submit">Update Expense</button>

        </form>

    </div>

</body>
</html>
