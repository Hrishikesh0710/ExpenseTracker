<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="com.dao.ExpenseDAO"%>
<%@ page import="com.model.Expense"%>
<%@ page import="java.util.*"%>

<%
Integer userId = (Integer) session.getAttribute("userId");

if (userId == null) {
	response.sendRedirect("Login.jsp");
	return;
}

List<Expense> expenses = ExpenseDAO.getAllExpenses(userId);
request.setAttribute("expenses", expenses);
%>

<!DOCTYPE html>
<html>
<head>
<title>My Expenses</title>

<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f5f5f5;
	margin: 0;
	padding: 40px 0;
	display: flex;
	justify-content: center;
}

.container {
	width: 90%;
	max-width: 1000px;
	background: white;
	padding: 40px 50px;
	border-radius: 12px;
	box-shadow: 0 4px 20px rgba(0, 0, 0, 0.12);
}

h1 {
	text-align: center;
	margin-bottom: 25px;
	font-size: 26px;
	color: #333;
}

.expense-card {
	background: #fff;
	padding: 22px;
	margin-bottom: 20px;
	border-radius: 10px;
	box-shadow: 0 3px 12px rgba(0, 0, 0, 0.10);
}

.expense-title {
	font-size: 20px;
	font-weight: bold;
	color: #4CAF50;
	margin-bottom: 8px;
}

.expense-row {
	font-size: 16px;
	margin-bottom: 6px;
	color: #333;
}

.label {
	font-weight: bold;
}

.actions {
	margin-top: 12px;
}

.btn {
	padding: 8px 15px;
	border-radius: 6px;
	border: none;
	cursor: pointer;
	font-size: 14px;
	margin-right: 8px;
}

.edit-btn {
	background-color: #007bff;
	color: white;
}

.no-data {
	text-align: center;
	font-size: 18px;
	color: #777;
	margin-top: 30px;
}
</style>
</head>
<body>

	<div class="container">

	
		<div
			style="display: flex; justify-content: flex-start; margin-bottom: 15px;">
			<a href="Home.jsp">
				<button
					style="padding: 8px 15px; background-color: #4CAF50; border: none; border-radius: 6px; color: white; cursor: pointer; font-size: 14px;">
					← Back to Home</button>
			</a>
		</div>

		<h1>Your Expense List</h1>

		<c:if test="${empty expenses}">
			<p class="no-data">You have not added any expenses yet.</p>
		</c:if>

		<c:forEach var="e" items="${expenses}">
			<div class="expense-card">

				<div class="expense-title">${e.name}</div>

				<div class="expense-row">
					<span class="label">Amount:</span> ₹${e.amount}
				</div>
				<div class="expense-row">
					<span class="label">Date:</span> ${e.date}
				</div>
				<div class="expense-row">
					<span class="label">Description:</span> ${e.description}
				</div>

				<div class="actions">
					<a href="updateexpense.jsp?id=${e.id}">
						<button class="btn edit-btn">Edit</button>
					</a>
				</div>

			</div>
		</c:forEach>

	</div>

</body>
</html>
