package io.github.alexandratomulet.lab1;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ControllerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String page = request.getParameter("page");

        String userAgent = request.getHeader("User-Agent");

        if ("Lab1-Desktop-App".equals(userAgent)) {
            response.setContentType("text/plain");
            response.setCharacterEncoding("UTF-8");

            PrintWriter out = response.getWriter();
            out.println(page);

            return;
        }

        if (page == null) {
            response.setContentType("text/html");
            response.setCharacterEncoding("UTF-8");

            PrintWriter out = response.getWriter();

            out.println("""
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <title>Lab 1 - Welcome</title>
                </head>
                <body>

                    <h1>Welcome to Lab 1!</h1>

                    <form action="controller" method="get">
                        <label for="page">Select a page:</label>

                        <select name="page" id="page">
                            <option value="1">Page 1</option>
                            <option value="2">Page 2</option>
                        </select>

                        <button type="submit">Go</button>
                    </form>

                </body>
                </html>
                """);

            return;
        }

        if (page.equals("1")) {
            request.getRequestDispatcher("/page1.html")
                    .forward(request, response);

        } else if (page.equals("2")) {
            request.getRequestDispatcher("/page2.html")
                    .forward(request, response);

        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid page parameter");
        }

        System.out.println("===== NEW REQUEST =====");
        System.out.println("Method: " + request.getMethod());
        System.out.println("Client IP: " + request.getRemoteAddr());
        System.out.println("User-Agent: " + request.getHeader("User-Agent"));
        System.out.println("Languages: " + request.getHeader("Accept-Language"));
        System.out.println("Page parameter: " + request.getParameter("page"));
        System.out.println("=======================");
    }
}