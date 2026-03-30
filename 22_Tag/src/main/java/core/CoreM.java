package core;

import javax.servlet.http.HttpServletRequest;



import java.time.LocalDate;
import java.util.ArrayList;

public class CoreM {
    public static void work(HttpServletRequest request) {
        //값받기
      int year=Integer.parseInt(  request.getParameter("y"));
        System.out.println(year);

        int curYear= LocalDate.now().getYear();
        int age= curYear-year +1;
        request.setAttribute("age", age);


        int[] ar= {1,2,3,4,5};
        request.setAttribute("ar", ar);

      ArrayList<Menu> menus= new ArrayList<>();
        menus.add(new Menu("울면",9000));
      menus.add(new Menu("양장피",25000));
      menus.add(new Menu("어향가지",32000));
      menus.add(new Menu("고추잡채",23000));
      menus.add(new Menu("짜장면",8000));

      request.setAttribute("menus", menus);

        }
}
