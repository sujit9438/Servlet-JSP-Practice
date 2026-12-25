package SecondAssignment;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/sa2")
public class second_2 extends GenericServlet
{

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		PrintWriter pw=arg1.getWriter();
		arg1.setContentType("text/html");
		
		String pname=arg0.getParameter("pname");
		String pId=arg0.getParameter("pid");
		int productQuan=Integer.parseInt(arg0.getParameter("pq"));
		double productPrice=Double.parseDouble(arg0.getParameter("price"));
		
		
		
		if(productQuan<=5)
		{
			productPrice=productPrice+(productPrice*0.1);
			 
			pw.println("<br> Product Name :"+pname);
			pw.println("<br> Product ID  :"+pId);
			pw.println("<br> Product Quantity :"+productQuan);
			pw.println("<br> Product Price  : "+productPrice);
		}
		
		
	}

}
