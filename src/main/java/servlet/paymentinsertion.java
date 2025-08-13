package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.paymentdao;
import dbconnections.paymentdbconnections;
import models.payment;
@WebServlet("/paymentregister")
public class paymentinsertion  extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	long paymentid=Long.parseLong(req.getParameter("paymentid"));
	long paymentamount=Long.parseLong(req.getParameter("paymentamount"));
	String paymentmethod=req.getParameter("paymentmethod");
	String paymentstatus=req.getParameter("paymentstatus");
	payment p=new payment(paymentid,paymentamount,paymentmethod,paymentstatus);
	paymentdao dao=new paymentdao(paymentdbconnections.getconnection());
	 boolean f=dao.addpayment(p);
	if(f) {
		resp.sendRedirect("paymentdashboard.jsp");
		
	}else {
		resp.sendRedirect("paymentregistration.jsp");
	}
}
}
