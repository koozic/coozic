package com.cw._4_db_web;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ResM {
    public static void showAllRes(HttpServletRequest request) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select * from restaurant_test";
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            ArrayList<ResVO> restaurants = new ArrayList<>();
            while (rs.next()) {
                ResVO resVO = new ResVO();
                resVO.setNo(rs.getInt("r_no"));
                resVO.setName(rs.getString("r_name"));
                resVO.setPlace(rs.getString("r_place"));
                resVO.setImg(rs.getString("r_img"));
                restaurants.add(resVO);

            }
            request.setAttribute("restaurants", restaurants);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, rs);

        }


    }

    public static void addRes(HttpServletRequest req) throws SQLException {

        String savapath = req.getSession().getServletContext().getRealPath("upload");
        System.out.println(savapath);
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            MultipartRequest mr = new MultipartRequest(req,
                    savapath, 1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy()
            );

            String name = mr.getParameter("name");
            String place = mr.getParameter("place");
            String img = mr.getFilesystemName("img");

            String sql="insert into restaurant_test values(restaurant_test_seq.nextval,?,?,?)";


            conn=DBManager.connect();
            pstmt=conn.prepareStatement(sql);

            pstmt.setString(1,name);
            pstmt.setString(2,place);
            pstmt.setString(3,img);
            if(pstmt.executeUpdate()==1){
                System.out.println("add success");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            DBManager.close(conn,pstmt,null);
        }





    }

    public static void delRes(HttpServletRequest request) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "delete from restaurant_test where r_no=?";
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1,request.getParameter("no"));

        if (pstmt.executeUpdate()==1){
            System.out.println("delete success");
        }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, rs);

        }


    }

    public static void upResName(HttpServletRequest request) {

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "update  restaurant_test set r_name =? where r_no=?";
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1,request.getParameter("n"));
            pstmt.setString(2,request.getParameter("pk"));

            if (pstmt.executeUpdate()==1){
                System.out.println("update success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, null);

        }
    }
}
