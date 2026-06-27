package com.loginproject.loginpage;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/changePassword")
public class ChangePassword extends HttpServlet {
    private static final String url = "jdbc:mysql://localhost:3306/test";
    private static final String userName = "root";
    private static final String password = "";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url,userName,password);

            String query = "UPDATE login SET password = ? WHERE username = ?";


            PreparedStatement preparedStatement1=con.prepareStatement(query);



//            ResultSet rs= preparedStatement1.executeQuery();
//            String dbPassword = null;
            String username=req.getParameter("username");
            String userpass=req.getParameter("newPassword");
            String confirmpass=req.getParameter("confirmPassword");

            //checking password and reentered pass is matching or not
            if(userpass.equals(confirmpass)){

                    preparedStatement1.setString(1,userpass);
                    preparedStatement1.setString(2,username);


            }else{
                PrintWriter out= resp.getWriter();
                out.print("Doesn't Match Password");


            }
            int rs=preparedStatement1.executeUpdate();

            if(rs>0){
                PrintWriter out= resp.getWriter();
                out.print("successfull Password changed");


                RequestDispatcher rd = req.getRequestDispatcher("passchangesuccess.jsp");
                rd.forward(req, resp);

            }else{
                System.out.println("error in query execution");
            }









            preparedStatement1.close();
            con.close();


        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
