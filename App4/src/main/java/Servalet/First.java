
package Servalet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/four")
public class First extends GenericServlet
{
    @Override
    public void service(ServletRequest req, ServletResponse res)
            throws ServletException, IOException
    {
        req.setCharacterEncoding("UTF-8");
        res.setContentType("text/html;charset=UTF-8");

        PrintWriter pw = res.getWriter();

        String name = req.getParameter("name");

        int sub1, sub2, sub3;

        try
        {
            sub1 = Integer.parseInt(req.getParameter("sub1"));
            sub2 = Integer.parseInt(req.getParameter("sub2"));
            sub3 = Integer.parseInt(req.getParameter("sub3"));

            if (sub1 < 0 || sub1 > 100 ||
                sub2 < 0 || sub2 > 100 ||
                sub3 < 0 || sub3 > 100)
            {
                pw.println("<h2>Marks must be between 0 and 100!</h2>");
                return;
            }
        }
        catch (NumberFormatException e)
        {
            pw.println("<h2>Please enter valid marks!</h2>");
            return;
        }

        double avg = (sub1 + sub2 + sub3) / 3.0;

        String grade;

        if(avg >= 90)
        {
            grade = "A";
        }
        else if(avg >= 65)
        {
            grade = "B";
        }
        else if(avg >= 35)
        {
            grade = "C";
        }
        else
        {
            grade = "F";
        }

        pw.println("<!DOCTYPE html>");
        pw.println("<html>");
        pw.println("<head>");
        pw.println("<title>Student Result</title>");

        pw.println("<style>");

        pw.println("body {"
                + "background: linear-gradient(135deg,#080d1c,#263c88,#702c91);"
                + "font-family: Arial;"
                + "display:flex;"
                + "justify-content:center;"
                + "align-items:center;"
                + "min-height:100vh;"
                + "margin:0;"
                + "color:white;"
                + "}");

        pw.println(".card {"
                + "width:400px;"
                + "padding:35px;"
                + "background:rgba(255,255,255,0.09);"
                + "border:1px solid rgba(255,255,255,0.2);"
                + "border-radius:18px;"
                + "box-shadow:0 15px 40px rgba(0,0,0,0.4);"
                + "}");

        pw.println("h1 {text-align:center;color:#a5b4fc;}");

        pw.println(".info {"
                + "background:rgba(255,255,255,0.07);"
                + "padding:13px;"
                + "margin:12px 0;"
                + "border-radius:8px;"
                + "display:flex;"
                + "justify-content:space-between;"
                + "}");

        pw.println(".grade {"
                + "text-align:center;"
                + "font-size:25px;"
                + "color:#a5b4fc;"
                + "font-weight:bold;"
                + "margin-top:20px;"
                + "}");

        pw.println("</style>");
        pw.println("</head>");

        pw.println("<body>");

        pw.println("<div class='card'>");

        pw.println("<h1>Student Result</h1>");

        pw.println("<div class='info'>Student Name <b>"
                + escapeHTML(name) + "</b></div>");

        pw.println("<div class='info'>Subject 1 <b>"
                + sub1 + "</b></div>");

        pw.println("<div class='info'>Subject 2 <b>"
                + sub2 + "</b></div>");

        pw.println("<div class='info'>Subject 3 <b>"
                + sub3 + "</b></div>");

        pw.println("<div class='info'>Average <b>"
                + String.format("%.2f", avg) + "</b></div>");

        pw.println("<div class='grade'>Grade : " + grade + "</div>");

        pw.println("</div>");

        pw.println("</body>");
        pw.println("</html>");
    }

    private String escapeHTML(String value)
    {
        if(value == null)
            return "";

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
