<%--
  Created by IntelliJ IDEA.
  User: itz_suyu_21
  Date: 26-06-2026
  Time: 13:26
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>SignUp Page</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="container">
    <h2>Sign Up</h2>

    <form action="signup" method="post">
        <input type="text" name="name" placeholder="Enter Name" required>

        <input type="text" name="username" placeholder="Enter Username" required>

        <input type="password" name="password" placeholder="Enter Password" required>

        <button type="submit">Sign Up</button>
    </form>

    <p>Already have an account?
        <a href="login.jsp">Login</a>
    </p>
</div>


</body>
</html>
