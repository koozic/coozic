package com.cw._4_db_web;

import lombok.SneakyThrows;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ResDelC", value = "/del")
public class ResDelC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //삭제하는일
        ResM.delRes(request);

        //어디로?
    response.sendRedirect("show");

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