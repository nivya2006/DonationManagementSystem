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
<input type="hidden" name="operation" value="viewRecord"/>
<p>DonorName:<input type="text" name="donorName" /></p>
<p>DonationDate:<input type="date" name="date" /></p>
<p><button type="submit">view</button></p>
</form>
</body>
</html>