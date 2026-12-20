package com.srinutechguru;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class GreetingServlet extends HttpServlet {
    public String buildGreeting(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, SrinuTechGuru Learner!";
        }
        return "Hello, " + name.trim() + "!";
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        String message = buildGreeting(req.getParameter("name"));
        resp.getWriter().println("<h1>" + message + "</h1>");
    }
}
