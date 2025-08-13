package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.paymentdao;
import dbconnections.paymentdbconnections;
import models.payment;
@WebServlet("/delete")
public class paymentdeletion extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
   long paymentId = Long.parseLong(req.getParameter("paymentid"));
   paymentdao dao=new paymentdao(paymentdbconnections.getconnection());
   boolean f= dao.deletepayment(paymentId);
   if(f) {
	   resp.sendRedirect("paymentdashboard.jsp");
   }else {
	   resp.sendRedirect("paymentdashboard.jsp");
   }
    }
   }       