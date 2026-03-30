package com.example.sc;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Model {

    public static void make(HttpServletRequest request, HttpServletResponse response) {
        String bbb = "zzz";
        request.setAttribute("b", bbb);
        request.getParameter("a");

        //param,attr
        //특성 third에서 못씀

        //session,cookie
        String ccc = "세션";
        HttpSession hs = request.getSession();
        hs.setAttribute("c", ccc);
        hs.setMaxInactiveInterval(10);
        //서버 클라이언트 연결상태(접속한거)
        //연결만 살아아ㅣㅅ으면 이 사이트 어디에서든 사용가능

        //연결이 끊어지면 못씀(접속종료/브라우저 다 닫은거)
        //세션 유지시간(기본30분)
        //유시시간이내 요청안일어나면 아웃
        //시간대에 요청등 작업을 하면 갱신된다

        //cookie
        //사용자 컴퓨터에 파일로 저장.
        //브라우저를 꺼도,접속을 끊어도, 재부팅을 해도 살아있음

        //시간제한 걸 수 있음

        String ddd = "쿠키";
        Cookie cookie = new Cookie("d", ddd);
        cookie.setMaxAge(5 * 60);//5분
        response.addCookie(cookie);
        /*
         * parameter-V에서 만든 값(html,jsp,get요청 form->inputname)
         * -값을 읽을때
         * java:request.getParameter("이름)
         *EL-${param.이름} 여기서 이름은 택배박스 운송장스티커이다라고 생각하면 좋아
         *
         *
         *
         * -String,String[] 배열은 check박스사용시 req.value뭐시기있음 보면알아
         * req택배기사가 전달~
         * aatr-M에서 만든다 java에서 만든거다
         * java:request.getAttribute("이름)
         * -EL-${이름}
         *
         *
         *
         * Object 다 되는거야 왜? 오브젝은 최상위거든 전국구거든 re에 실려서 전송가능
         *
         *
         * */
        /*
                        cookie  -   java에서 만든값


값 읽을떄
                          EL : ${cookie.쿠키이름.value}
                          java :*/


    }

    public static void printSC(HttpServletRequest request) {
            /*session.attr -java(M,C)-서버~~~클라이언트 연결상태에 담김 (택배차 안에 있어? 기사가잇어?)
                object 특징은 시간제한이 있어 기본 30분
            값 읽을때
            JAVA:request.getSession().getAttribute("이름")
             EL:${이름}/${sessionScope.이름}
            */
        // HttpSession hs=  request.getSession();
        //  hs.getAttribute("c");
        Object session = request.getSession().getAttribute("c");
        System.out.println(session);
            /*
                        cookie  -   java에서 만든값


값 읽을떄
                          EL : ${cookie.쿠키이름.value}
                          java :*/

        Cookie[] cookies = request.getCookies();
        for (Cookie cookie : cookies) {
            System.out.println(cookie.getName());
            if (cookie.getName().equals("d")) {
                System.out.println(cookie.getValue());
            }

        }

    }
}
