<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value="newRecord"/>
<p>DonorName:<input type="text" name="donorName" /></p>
<p>Amount:<input type="number" name="amount" /></p>
<p>DonoationType:<input type="text" name="donationType" /></p>
<p>DonationDate:<input type="date" name="date" /></p>
<p>Remarks:<input type="text" name="remarks" /></p>
<p><button type="submit">Submit</button></p>
</form>
</body>
</html>