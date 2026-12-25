package SecondAssignment;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/sa1")
public class Seond1 extends GenericServlet
{

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		
		PrintWriter pw=arg1.getWriter();
		arg1.setContentType("text/html");
		
		String uname=arg0.getParameter("uname");
		String pwd=arg0.getParameter("pwd");
		
		if(uname.equals("Sujit") && pwd.equals("java is awesome"))
		{
			pw.println("<br>Sujit");
			pw.println("You did the TASK!!!");
		}
	}

}
