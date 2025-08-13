
<%@page import="models.payment"%>
<%@page import="java.util.List"%>
<%@page import="dbconnections.paymentdbconnections"%>
<%@page import="dao.paymentdao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<button><a href="paymentregistration.jsp">Add payment</a></button>
<table border="1">
<thead>
<tr>
<th>paymentid</th>
<th>paymentamount</th>
<th>paymentmethod</th>
<th>paymentstatus</th>
<th>actions</th>
</tr>
</thead>
<tbody>
<%
paymentdao  dao=new paymentdao(paymentdbconnections.getconnection());
List<payment> li=dao.getallPayment();
for (payment p:li){
%>
<tr>
<td><%=p.getPaymentid() %></td>
<td><%=p.getPaymentamount() %></td>
<td><%=p.getPaymentmethod() %></td>
<td><%=p.getPaymentstatus() %></td>
<td>
<button><a href="paymentinsertion.jsp?paymentid=<%=p.getPaymentid() %>">Edit</a></button>
<button><a href="delete?paymentid=<%=p.getPaymentid() %>" >Delete</
a></button>
</td>
</tr>
<%} %>
</tbody>
</table>
</body>
</html>