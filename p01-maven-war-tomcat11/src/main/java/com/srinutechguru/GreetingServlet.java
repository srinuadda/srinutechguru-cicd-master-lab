package com.srinutechguru;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class GreetingServlet extends HttpServlet {

    public String buildGreeting(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, SrinuTechGuru Learner!";
        }
        return "Hello, " + escapeHtml(name.trim()) + "!";
    }

    String escapeHtml(String input) {
        return input
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        resp.setContentType("text/html;charset=UTF-8");
        String message = buildGreeting(req.getParameter("name"));
        try (PrintWriter out = resp.getWriter()) {
            out.println("<h1>" + message + "</h1>");
        } catch (IOException e) {
            getServletContext().log("Failed to write greeting response", e);
        }
    }
}
