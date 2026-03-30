package com.example.el.bmi;

import javax.servlet.http.HttpServletRequest;

public class Bmi {
    public static void getBmi(HttpServletRequest request) {
        String name = request.getParameter("name");
        double height = Double.parseDouble(request.getParameter("height"));
        double weight = Double.parseDouble(request.getParameter("weight"));
        double bmi = weight / ((height/100)*(height/100));
        System.out.println(height);
        System.out.println(weight);
        System.out.println(bmi);

        String result = "";

        if (bmi < 18.5) {
            result = "저체중";

        } else if (bmi < 22.9) {
            result = "정상";

        } else if (bmi < 24.9) {
            result = "비만 전단계";

        } else if (bmi < 29.9) {
            result = "1단계 비만";

        } else if (bmi < 34.9) {
            result = "2단계 비만";

        } else {
            result = "3단계 비만";

        }

        BmiFin bmiFin = new BmiFin (name, height, weight, bmi, result);
        request.setAttribute("bmiss", bmiFin);

    }
}
