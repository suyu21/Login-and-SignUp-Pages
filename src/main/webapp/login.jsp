<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login Here</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">
    <h2>Login</h2>

    <form action="login" method="post">

        <input type="text" name="username" placeholder="Enter Username" required>

        <input type="password" name="password" placeholder="Enter Password" required>

        <div class="forgot-password">
            <a href="forgotpasspage.jsp">Forgot Password?</a>
        </div>

        <button type="submit">Login</button>

    </form>

    <p>
        Don't have an account?
        <a href="index.jsp">Sign Up</a>
    </p>
</div>

</body>
</html>