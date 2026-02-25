package demo;

import java.beans.Statement;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class regestrationservlet extends HttpServlet {
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

String firstname=req.getParameter("firstname");
	String lastname=req.getParameter("lastname");
	String username=req.getParameter("username");
	String email=req.getParameter("email");
	String password=req.getParameter("password");
	String number=req.getParameter("number");
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/register","root","root");
		String sql="insert into registration(firstname,lastname,username,email,password,number)values(?,?,?,?,?,?)";
		PreparedStatement pmst=con.prepareStatement(sql);
		pmst.setString(1, firstname);
		pmst.setString(2, lastname);
		pmst.setString(3, username);
		pmst.setString(4, email);
		pmst.setString(5, password);
		pmst.setString(6, number);
		int i=pmst.executeUpdate();
		if(i>0) {
		System.out.println("welcome.jsp");
	} 
	else {
		System.out.println("regester.jsp");
	}
	con.close();
	pmst.close();
	
}catch (Exception e) {
		e.printStackTrace();
	}
}
}
