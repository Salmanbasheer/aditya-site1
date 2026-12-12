package com.aditya.portal;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class JoiningServlet extends HttpServlet {

    private static final List<JoiningApplication> applications =
            Collections.synchronizedList(new ArrayList<>());

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String appId = "ADU-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String joiningType = req.getParameter("joiningType");
        String fullName = req.getParameter("fullName");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String program = req.getParameter("program");
        String qualification = req.getParameter("qualification");
        String preferredDate = req.getParameter("preferredDate");
        String notes = req.getParameter("notes");

        JoiningApplication app = new JoiningApplication(
                appId, joiningType, fullName, email, phone, program, qualification, preferredDate, notes
        );
        applications.add(app);

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html><html><head><title>Joining Application Submitted</title>");
            out.println("<style>body{font-family:Arial,sans-serif;background:#f4f6f9;padding:40px;}");
            out.println(".card{max-width:600px;margin:auto;background:white;padding:30px;border-radius:8px;border-top:5px solid #2e7d32;box-shadow:0 2px 10px rgba(0,0,0,0.1);}");
            out.println("h2{color:#2e7d32;} a{display:inline-block;margin-top:15px;color:#003366;font-weight:bold;}</style></head><body>");
            out.println("<div class='card'>");
            out.println("<h2>Joining Application Received!</h2>");
            out.println("<p><strong>Application ID:</strong> " + escapeHtml(appId) + "</p>");
            out.println("<p><strong>Category:</strong> " + escapeHtml(joiningType) + "</p>");
            out.println("<p><strong>Full Name:</strong> " + escapeHtml(fullName) + "</p>");
            out.println("<p><strong>Email:</strong> " + escapeHtml(email) + "</p>");
            out.println("<p><strong>Phone:</strong> " + escapeHtml(phone) + "</p>");
            out.println("<p><strong>Program / Dept:</strong> " + escapeHtml(program) + "</p>");
            out.println("<p><strong>Qualification:</strong> " + escapeHtml(qualification) + "</p>");
            out.println("<p><strong>Preferred Joining Date:</strong> " + escapeHtml(preferredDate) + "</p>");
            out.println("<p><strong>Status:</strong> Under Admission / HR Review</p>");
            out.println("<a href='joining.html'>Submit Another Application</a> | <a href='index.html'>Home</a>");
            out.println("</div></body></html>");
        }
    }

    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;");
    }
}
