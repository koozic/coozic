package com.example.el;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;

public class M {
    public static void calc(HttpServletRequest request) {
        String name = request.getParameter("n");
        int mid = Integer.parseInt(request.getParameter("m"));
        int last = Integer.parseInt(request.getParameter("f"));

        System.out.println(name);
        System.out.println(mid);
        System.out.println(last);
        double avg = (double) (mid + last) / 2;
        String grade = "F";
        if (avg > 90) {
            grade = "A";
        } else if (avg > 80) {
            grade = "B";
        } else if (avg > 70) {
            grade = "C";
        }
         Student st1 = new Student(name,mid,last,avg,grade);
        Student st2 =new Student();
        //Student st2 =new Student("s1",30,100,avg,grade);
        st2.setName("s1");
        st2.setMid(30);
        st2.setLast(100);
        st2.setAvg(65);
        st2.setGrade("F");
         request.setAttribute("student",st1);

         /// //////////////////

        request.setAttribute("a","hahah");
        request.setAttribute("b",12);
        int[] ar={3,6,9};
            request.setAttribute("c",ar);
        Student[]ss=new Student[2];
        ss[0]=st1;
        ss[1]=st2;
    request.setAttribute("d",ss);
    /// ////
        ArrayList<Student> students=new ArrayList<>();
    students.add(st1);
        students.add(ss[1]);
        students.add(new Student("S2",100,100,100,"A"));
        request.setAttribute("e",students);


    }
}
