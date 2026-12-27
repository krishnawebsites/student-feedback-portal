
package com.devops.feedback;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = {"/feedback", "/health"})
public class FeedbackServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        if (request.getServletPath().equals("/health")) {
            response.setContentType("text/plain;charset=UTF-8");
            out.println("Student Feedback Portal is UP");
            return;
        }

        out.println("<html><body>");
        out.println("<h1>Student Feedback Portal</h1>");
        out.println("<form method='post' action='feedback'>");
        out.println("Name: <input type='text' name='name' required><br><br>");
        out.println("Feedback: <textarea name='feedback' required></textarea><br><br>");
        out.println("<button type='submit'>Submit Feedback</button>");
        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String name = escapeHtml(request.getParameter("name"));
        String feedback = escapeHtml(request.getParameter("feedback"));

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Thank You!</h1>");
        out.println("<p>Thank you, " + name + ".</p>");
        out.println("<p>Your feedback: " + feedback + "</p>");
        out.println("</body></html>");
    }

    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
}
