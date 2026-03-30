package com.cw._4_db_web;

import lombok.SneakyThrows;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/show")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //전체 조회하는 일
        ResM.showAllRes(request);
        request.getRequestDispatcher("index.jsp").forward(request,response);//물건 가져가야지 포워드


    }

    @SneakyThrows
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //등록하는일
       ResM.addRes(req);
       // req.getRequestDispatcher("index.jsp").forward(req,resp);
        resp.sendRedirect("show");
    }

    public void destroy() {
    }
}