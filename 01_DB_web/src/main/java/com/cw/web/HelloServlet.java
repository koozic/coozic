package com.cw.web;

import lombok.SneakyThrows;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/show-all")
public class HelloServlet extends HttpServlet {


    @SneakyThrows
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
  //일->전체조회하는일
        //어디로?
      UserDAO.showAllPeople(request);

      request.getRequestDispatcher("output.jsp").forward(request, response);


    }

        @SneakyThrows
        public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //등록하는일
            UserDAO.addPeople(request);
            UserDAO.showAllPeople(request);

            request.getRequestDispatcher("output.jsp").forward(request, response);

            //어디로?
        }
    public void destroy() {
    }
}