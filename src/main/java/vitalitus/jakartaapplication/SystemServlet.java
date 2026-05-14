package vitalitus.jakartaapplication;

import com.sun.management.OperatingSystemMXBean;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.management.ManagementFactory;

@WebServlet("/info")
public class SystemServlet extends HttpServlet {
    OperatingSystemMXBean info = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean.class);

    String os = info.getName();
    String version = info.getVersion();
    int cores = info.getAvailableProcessors();

    long ram = info.getTotalMemorySize() / (1024 * 1024 * 1024);
    long freeRam = info.getFreeMemorySize() / (1024 * 1024 * 1024);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>"+ "Операційна система: " + os + " версія: " + version + "</h1>");
        out.println("<h2>"+ "Кількість ядер: " + cores + "</h2>");
        out.println("<h3>"+ "Кількість оперативної памяті: " + ram + "</h3>");
        out.println("<h4>"+ "Кількість вільної оперативної памяті: " + freeRam + "</h4>");
        out.println("</body></html>");
    }
}
