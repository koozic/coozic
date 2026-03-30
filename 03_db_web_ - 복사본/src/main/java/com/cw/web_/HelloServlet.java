package com.cw.web_;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/all")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    //전체조회 껍데기 3종 자바로 보내자
       request.setAttribute("members", MemberDAO.getAllMember());
        //끝나면 output으로가야지

        request.getRequestDispatcher("member_list.jsp").forward(request,response);

    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MemberDAO.insertMember(M.getMember(request));
     //   MemberDAO.getAllMember(request);
       // request.getRequestDispatcher("member_list.jsp").forward(request,response);
        response.sendRedirect("all");
    }
    public void destroy() {
    }
}