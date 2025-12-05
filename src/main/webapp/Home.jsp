<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Expense Tracker - Home</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            background-color: #f5f5f5;
            display: flex;
            justify-content: center;
            align-items: flex-start;
            min-height: 100vh;
            padding-top: 50px;
        }

        .card {
            width: 90%;
            max-width: 1000px;
            background: #ffffff;
            padding: 40px 60px;
            border-radius: 12px;
            box-shadow: 0px 4px 18px rgba(0, 0, 0, 0.15);
            text-align: center;
            position: relative;
        }

        /* 🔥 Logout Button */
        .logout-btn {
            position: absolute;
            top: 20px;
            right: 25px;
            padding: 8px 15px;
            background-color: #ff4b4b;
            border: none;
            border-radius: 6px;
            color: white;
            cursor: pointer;
            font-size: 14px;
            transition: 0.3s ease-in-out;
        }

        .logout-btn:hover {
            background-color: #e04343;
        }

        .card h1 {
            font-size: 32px;
            margin-bottom: 20px;
            color: #333;
        }

        .nav-links {
            margin-top: 10px;
            margin-bottom: 20px;
        }

        .nav-links a {
            margin: 0px 20px;
            font-size: 20px;
            font-weight: bold;
            color: #4CAF50;
            text-decoration: none;
        }

        .nav-links a:hover {
            text-decoration: underline;
        }

        .description {
            margin-top: 25px;
            font-size: 18px;
            color: #555;
            line-height: 1.5;
        }

    </style>
</head>
<body>

    <div class="card">

       
        <a href="Logout">
            <button class="logout-btn">Logout</button>
        </a>

        <h1>Welcome to Expense Tracker</h1>

        <div class="nav-links">
            <a href="addexpense.jsp">Add Expense</a>
            <a href="expenselist.jsp">Expense List</a>
        </div>

        <p class="description">
            Track and manage your expenses effectively. Use the navigation links 
            to add new expenses or view your expense history.
        </p>

    </div>

</body>
</html>
