package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServlet;

public class Servlet extends HttpServlet {
	
	public static int count = 3;
	
	@Override
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		
		String userName = req.getParameter("UserName");
		String password = req.getParameter("Password");
		
		PrintWriter out = resp.getWriter();
		
		if(password.equals("1234")) {
			out.println("Hey " + userName + ", Welcome to home page");
		}else if(count>0) {
//			out.println("<h2>Invalid user,you have limited attempts. Let's try again</h2>");
			System.out.println("count: " + count);
			count--;
			RequestDispatcher disp = req.getRequestDispatcher("index.html");
			
			disp.include(req, resp);
		}else {
			out.println("Hey " + userName + ", you are blocked");
		}
		
	}

}
