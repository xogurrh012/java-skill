package com.example.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * HttpServlet => Socket 서버에 http 프로토콜이 적용된 클래스스
 */
// 어노테이션 추가 주소?
@WebServlet("/what.k")
// 자바가 소켓에 http 프로토콜을 올려서 제공해주는 것
public class MyServlet extends HttpServlet {

    // 재정의
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("HelloWorld");
        resp.setHeader("Content-Type", "text/html");
        // 매개변수 사용
        PrintWriter out = resp.getWriter();
        out.println("<h1>GoodBye</h1>");

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("post ~~~~");
        PrintWriter out = resp.getWriter();
        out.println("<h1>Post</h1>");
    }

}
