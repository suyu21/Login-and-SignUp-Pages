package com.loginproject.loginpage;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.*;

@WebServlet("/insertdb")


public class InsertDB extends HttpServlet {

    private static final String url = "jdbc:mysql://localhost:3306/test";
    private static final String userName = "root";
    private static final String password = "";


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url,userName,password);

            String query="INSERT INTO login (name, username, password) VALUES (?, ?, ?)";


            PreparedStatement preparedStatement1=con.prepareStatement(query);
            preparedStatement1.setString(1,req.getParameter("name"));
            preparedStatement1.setString(2,req.getParameter("username"));
            preparedStatement1.setString(3,req.getParameter("password"));

            int rows = preparedStatement1.executeUpdate();

            if (rows > 0) {
                resp.sendRedirect("login.jsp");
            } else {
                resp.getWriter().println("Registration Failed");
            }







            preparedStatement1.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }



    }
}
