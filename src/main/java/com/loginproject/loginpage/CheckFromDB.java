package com.loginproject.loginpage;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


@WebServlet("/checkfromDB")
public class CheckFromDB extends HttpServlet {

    private static final String url = "jdbc:mysql://localhost:3306/test";
    private static final String userName = "root";
    private static final String password1 = "";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url,userName,password1);


            // for checking valid Login credentials

            String query2 = "SELECT password FROM login WHERE username=?";

            PreparedStatement preparedStatement = con.prepareStatement(query2);

            preparedStatement.setString(1,req.getAttribute("user").toString() );

            ResultSet rs= preparedStatement.executeQuery();
            String dbPassword = null;

            if (rs.next()) {
                dbPassword = rs.getString("password");
            }

            String enteredPassword = req.getAttribute("pass").toString();

            if (dbPassword != null && dbPassword.equals(enteredPassword)) {
                resp.sendRedirect("website.jsp");
            } else {
                resp.sendRedirect("login.jsp");
                System.out.println("Incorrect UserName or Password");
            }
            preparedStatement.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
