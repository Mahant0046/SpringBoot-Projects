package org.example;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServlet;
import java.io.IOException;
import java.io.PrintWriter;

public class HelloServlet extends HttpServlet {

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

        System.out.println("Hello from Servlet");
        res.setContentType("text/html");

        PrintWriter out =res.getWriter();
        out.println("<h1><b>Hello World!</b></h1>");
    }
}
