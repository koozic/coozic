package com.example.el.age;

import java.io.*;
import javax.management.modelmbean.ModelMBean;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/age")
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
   request.getRequestDispatcher("age/index.jsp").forward(request,response);
      /*  if (!request.getParameterNames().hasMoreElements()) {
            request.getRequestDispatcher("age/index.jsp").forward(request, response);

        } else {
            Model.calcAge(request); // request 안에는 birth랑 bean 들어있음
            request.getRequestDispatcher("age/output.jsp").forward(request, response);

        }*/
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Model.calcAge(request); // request 안에는 birth랑 bean 들어있음
        request.getRequestDispatcher("age/output.jsp").forward(request,response);

    }

    public void destroy() {
    }
}