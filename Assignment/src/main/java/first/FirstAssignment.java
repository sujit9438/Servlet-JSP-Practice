package first;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/fs")
public class FirstAssignment extends GenericServlet
{

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		
		PrintWriter pw=arg1.getWriter();
		arg1.setContentType("text/html");
		
		String name =arg0.getParameter("name");
		String empid =arg0.getParameter("id");
		String empSal =arg0.getParameter("sal");
		String empExp =arg0.getParameter("exp");
		
//		pw.println("<h1><br>Employee Details");
//		pw.println("<br>EmpName    :"+name);
//		pw.println("<br>EmpId     : "+empid);
//		pw.println("<br>EmpSal     "+empSal);
//		pw.println("<br>EmpExp     "+empExp);
		
		int exp=Integer.parseInt(empExp);
		int sal=Integer.parseInt(empSal);
		
		if(exp>=5)
		{
			sal=(int) (sal*0.1);
		}
	}

}
