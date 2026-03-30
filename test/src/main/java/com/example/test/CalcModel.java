package com.example.test;

import javax.servlet.http.HttpServletRequest;
import java.text.DecimalFormat;

public class CalcModel {
    public static void calcPrice(HttpServletRequest request) {
        String name = request.getParameter("name");
        int pool = Integer.parseInt(request.getParameter("pool"));
        double price = Double.parseDouble(request.getParameter("price"));
        DecimalFormat df = new DecimalFormat("#.##");
        String finalPrice = df.format(price / pool);


        Price price1 = new Price(name, finalPrice);
        request.setAttribute("price", price1);


    }
}
