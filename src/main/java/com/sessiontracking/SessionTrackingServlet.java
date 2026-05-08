package com.sessiontracking;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/SessionTracker")

public class SessionTrackingServlet extends HttpServlet {

    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws ServletException, IOException {

        // Get the session object
        // If session doesn't exist, create a new one
        HttpSession session = request.getSession(true);

        // Set session expiry time to 1 minute
        session.setMaxInactiveInterval(60);

        // Get user name from textbox
        String userName = request.getParameter("userName");

        // Store username in session
        if (userName != null && !userName.isEmpty()) {

            session.setAttribute("userName", userName);
        }

        // Get username from session
        String existingUser =
                (String) session.getAttribute("userName");

        // Get the session creation time
        Date createTime =
                new Date(session.getCreationTime());

        // Get the last access time
        Date lastAccessTime =
                new Date(session.getLastAccessedTime());

        // Get the session ID
        String sessionId = session.getId();

        // Get visit count
        Integer visitCount =
                (Integer) session.getAttribute("visitCount");

        if (visitCount == null) {

            visitCount = 1;

        } else {

            visitCount++;
        }

        // Store updated visit count
        session.setAttribute("visitCount", visitCount);

        // Set response content type
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Generate HTML response
        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");
        out.println("<title>Session Tracking Demo</title>");
        out.println("</head>");

        out.println("<body bgcolor='lightyellow'>");

        out.println("<h2>Session Management Example</h2>");

        // If username exists
        if (existingUser != null) {

            out.println("<h3 style='color:blue;'>");
            out.println("Hello " + existingUser + "!");
            out.println("</h3>");

            out.println("<p><b>Session ID :</b> "
                    + sessionId + "</p>");

            out.println("<p><b>Session Creation Time :</b> "
                    + createTime + "</p>");

            out.println("<p><b>Last Access Time :</b> "
                    + lastAccessTime + "</p>");

            out.println("<p><b>Visit Count :</b> "
                    + visitCount + "</p>");

            out.println("<p style='color:red;'>");
            out.println("Session will expire after 1 minute");
            out.println("</p>");
        }

        // First time user
        else {

            out.println("<form action='SessionTracker' method='get'>");

            out.println("Enter your name : ");

            out.println("<input type='text' name='userName'>");

            out.println("<input type='submit' value='Submit'>");

            out.println("</form>");
        }

        out.println("</body>");
        out.println("</html>");
    }
}