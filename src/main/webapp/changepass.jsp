<%--
  Created by IntelliJ IDEA.
  User: itz_suyu_21
  Date: 26-06-2026
  Time: 21:14
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
  <link rel="stylesheet" href="changepass.css">
</head>
<body>

<div class="container">

  <h2>Change Password</h2>

  <form action="changePassword" method="post">

    <input
            type="text"
            name="username"
            placeholder="Enter Username"
            required
    >

    <input
            type="password"
            name="newPassword"
            placeholder="Enter New Password"
            required
    >

    <input
            type="password"
            name="confirmPassword"
            placeholder="Confirm New Password"
            required
    >

    <button type="submit">Change Password</button>

  </form>

  <p>
    <a href="login.jsp">Back to Login</a>
  </p>

</div>

</body>
</html>
