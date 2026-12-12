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

public class PermissionServlet extends HttpServlet {

    private static final List<PermissionRequest> requests =
            Collections.synchronizedList(new ArrayList<>());

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String role = req.getParameter("role");
        String applicantId = req.getParameter("applicantId");
        String fullName = req.getParameter("fullName");
        String department = req.getParameter("department");
        String permissionType = req.getParameter("permissionType");
        String date = req.getParameter("date");
        String reason = req.getParameter("reason");

        PermissionRequest request = new PermissionRequest(
                role, applicantId, fullName, department, permissionType, date, reason
        );
        requests.add(request);

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html><html><head><title>Request Submitted</title>");
            out.println("<style>body{font-family:Arial,sans-serif;background:#f4f6f9;padding:40px;}");
            out.println(".card{max-width:600px;margin:auto;background:white;padding:30px;border-radius:8px;box-shadow:0 2px 10px rgba(0,0,0,0.1);}");
            out.println("h2{color:#2e7d32;} a{display:inline-block;margin-top:15px;color:#003366;font-weight:bold;}</style></head><body>");
            out.println("<div class='card'>");
            out.println("<h2>Permission Request Submitted!</h2>");
            out.println("<p><strong>Role:</strong> " + escapeHtml(role) + "</p>");
            out.println("<p><strong>ID:</strong> " + escapeHtml(applicantId) + "</p>");
            out.println("<p><strong>Name:</strong> " + escapeHtml(fullName) + "</p>");
            out.println("<p><strong>Department:</strong> " + escapeHtml(department) + "</p>");
            out.println("<p><strong>Type:</strong> " + escapeHtml(permissionType) + "</p>");
            out.println("<p><strong>Date:</strong> " + escapeHtml(date) + "</p>");
            out.println("<p><strong>Reason:</strong> " + escapeHtml(reason) + "</p>");
            out.println("<p><strong>Status:</strong> Pending Approval</p>");
            out.println("<a href='permissions.html'>Submit Another Request</a> | <a href='index.html'>Home</a>");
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
