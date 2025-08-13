<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
		<form action="paymentregister" method="post">
			<input type="text" placeholder="enter payment id" name="paymentid"><br />
			<input type="text" placeholder="enter payment amount"
				name="paymentamount"><br /> 
			<input type="text"
				placeholder="enter payment method" name="paymentmethod"><br />
			<input type="text" placeholder="enter payment status"
				name="paymentstatus"><br />
			<button type="submit">Submit</button>
		</form>
	</center>
</body>
</html>