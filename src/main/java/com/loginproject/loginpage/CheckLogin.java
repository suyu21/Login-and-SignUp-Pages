package com.loginproject.loginpage;

import jakarta.annotation.Nonnull;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

import java.io.IOException;

@WebServlet("/signup")
public class CheckLogin extends HttpServlet{
    @Override
    protected void doPost(@Nonnull HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String name=req.getParameter("name");
        String username=req.getParameter("username");
        String password=req.getParameter("password");


        req.setAttribute("name",name);
        req.setAttribute("username",username);
        req.setAttribute("password",password);


        RequestDispatcher rd=req.getRequestDispatcher("insertdb");
        rd.forward(req,resp);





    }
}