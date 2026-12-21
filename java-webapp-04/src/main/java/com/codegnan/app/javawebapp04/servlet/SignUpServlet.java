package com.codegnan.app.javawebapp04.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SignUpServlet extends HttpServlet{
   @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	resp.setContentType("text/html");
	PrintWriter out = resp.getWriter();
	
	String firstName = req.getParameter("fname");
	String lastName = req.getParameter("lname");
	String  eamil = req.getParameter("emadd");
	String dateOfBirth = req.getParameter("dob");
	String  password= req.getParameter("pass");
	String country = req.getParameter("country");
	String address = req.getParameter("addr");
	String gender = req.getParameter("gender");
	String[] preferences = req.getParameterValues("pref");
	
	out.println("<!DOCTYPE html>");
	out.println("<html>");
	out.println("<head>");
	out.println("<meta charset=\"UTF-8\">");
	out.println("<title>Insert title here</title>");
	out.println("</head>");
	out.println("<body>");
	out.println("First Name:"+firstName);
	out.println("<br>Last Name:"+lastName);
	out.println("<br>Email Addredd:"+eamil);
	out.println("<br>Date of Birth:"+dateOfBirth);
	out.println("<br>Password :"+password);
	out.println("<br>Country:"+country);
	out.println("<br>Address :"+address);
	out.println("<br>Gender :"+gender);
	for(String preference : preferences) {
		out.println("<br>Preference:"+preference);
	}
	out.println("</body>");
	out.println("</html>");
}
}
