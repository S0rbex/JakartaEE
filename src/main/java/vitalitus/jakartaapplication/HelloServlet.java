package vitalitus.jakartaapplication;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/surname")
public class HelloServlet extends HttpServlet {
    private static final String SURNAME = "ПРІЗВИЩЕ: МАРТИНИШИН";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + SURNAME + "</h1>");
        out.println("</body></html>");
    }
}