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

@WebServlet("/forgotPassword")
public class ForgotPass extends HttpServlet {
    private static final String url = "jdbc:mysql://localhost:3306/test";
    private static final String userName = "root";
    private static final String password = "";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url,userName,password);

            String query="SELECT password from login WHERE username=?";


            PreparedStatement preparedStatement1=con.prepareStatement(query);

            preparedStatement1.setString(1,req.getParameter("username"));


            ResultSet rs= preparedStatement1.executeQuery();
            String dbPassword = null;

            if (rs.next()) {
                dbPassword = rs.getString("password");
            }

            if(dbPassword!=null){
                resp.sendRedirect("changepass.jsp");
            }else{
                PrintWriter out= resp.getWriter();
                out.print("Invalid Username");
            }







            preparedStatement1.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
