package com.cw.web_;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "MemberUPC", value = "/up")
public class MemberUPC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //수정하는일
        MemberDAO.updateMemberName(M.getMember(request));
        //어디로?


        //request.getRequestDispatcher("member_list.jsp").forward(request, response);
    response.sendRedirect("all");

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    }
    public void destroy() {
    }
}