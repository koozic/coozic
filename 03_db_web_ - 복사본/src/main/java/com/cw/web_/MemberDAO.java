package com.cw.web_;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {
    public static ArrayList<MemberDTO> getAllMember() {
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

            return members;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, rs);
        }


        return null;
    }

    public static void insertMember(MemberDTO member) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "insert into member_test values (member_test_seq.nextval,?,?)";

        try {
            conn = DBManager.connect();

            pstmt = conn.prepareStatement(sql);



        String name=member.getName();
        int age= member.getAge();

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

    public static void delete(MemberDTO member) {
        Connection conn=null;
        PreparedStatement pstmt=null;
        String sql = "delete from member_test where m_no=?";
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);

           int no=member.getNo();
            pstmt.setInt(1,no);
            if(pstmt.executeUpdate()==1){
                System.out.println("deleted");
            }


        }catch (Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(conn, pstmt, null);
        }

    }

    public static void updateMemberName(MemberDTO member) {
    Connection conn = null;
    PreparedStatement pstmt = null;
    String sql = "update member_test set m_name=? where m_no=?";

    try {
       conn= DBManager.connect();
       pstmt = conn.prepareStatement(sql);
       int no= member.getNo();
       String name=member.getName();
       pstmt.setString(1,name);
       pstmt.setInt(2,no);

       if(pstmt.executeUpdate()==1){
           System.out.println("updated");
       }

    }catch (Exception e){}
   finally {

    }
    }
}
