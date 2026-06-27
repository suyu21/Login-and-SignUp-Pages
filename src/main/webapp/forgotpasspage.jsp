<%--
  Created by IntelliJ IDEA.
  User: itz_suyu_21
  Date: 26-06-2026
  Time: 21:03
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Forgot Password?</title>
    <link rel="stylesheet" href="forgot.css">
</head>
<body>

<div class="container">

    <h2>Forgot Password</h2>

    <p>Please enter your username.</p>

    <form action="forgotPassword" method="post">

        <input
                type="text"
                name="username"
                placeholder="Enter Username"
                required
        >

        <button type="submit">Continue</button>

    </form>

    <p>
        <a href="login.jsp">Back to Login</a>
    </p>

</div>

</body>
</html>
