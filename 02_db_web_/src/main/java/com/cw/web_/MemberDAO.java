package com.cw.web_;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {
    public static void getAllMember(HttpServletRequest request) {
        //3종 껍데기 or 값받기
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select * from member_test";
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            int no, age;
            String name = "";
            MemberDTO memberDTO = null;
            ArrayList<MemberDTO> members =new ArrayList<>();
            while (rs.next()) {
                no = rs.getInt("m_no");
                name = rs.getString(2);
                age = rs.getInt(3);
                memberDTO = new MemberDTO(no,name,age);
                members.add(memberDTO);
            }
            System.out.println(members);
            request.setAttribute("members", members);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, rs);
        }


    }

    public static void insertMember(HttpServletRequest request) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "insert into member_test (m_no,m_name,m_age) values (member_test_seq.nextval,?,?)";

            String name;
            int age;
        try {
            request.setCharacterEncoding("UTF-8");
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            name=request.getParameter("n");
            age=Integer.parseInt(request.getParameter("a"));

            pstmt.setString(1, name);
            pstmt.setInt(2, age);

            if(pstmt.executeUpdate()==1){
                System.out.println("good");
            }
        }catch (Exception e){

        }finally {
            DBManager.close(conn, pstmt, null);

        }
    }

    public static void delete(HttpServletRequest request) {
        Connection conn=null;
        PreparedStatement pstmt=null;
        String sql = "delete from member_test where m_no=?";
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            String no=request.getParameter("num");
            pstmt.setString(1,no);
            if(pstmt.executeUpdate()==1){
                System.out.println("deleted");
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(conn, pstmt, null);
        }

    }

    public static void updateMemberName(HttpServletRequest request) {
    Connection conn = null;
    PreparedStatement pstmt = null;
    String sql = "update member_test set m_name=? where m_no=?";

    try {
       conn= DBManager.connect();
       pstmt = conn.prepareStatement(sql);
       String num=request.getParameter("num");
       String name =request.getParameter("name");
       pstmt.setString(1,name);
       pstmt.setString(2,num);

       if(pstmt.executeUpdate()==1){
           System.out.println("updated");
       }

    }catch (Exception e){}
   finally {

    }
    }
}
