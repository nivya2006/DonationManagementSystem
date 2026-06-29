<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.wipro.donation.bean.DonationBean" %>
     <%@ page import="java.util.*" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <%
    List<DonationBean>list=(ArrayList<DonationBean>)request.getAttribute("list");
   if(list.isEmpty()){
	   out.print(request.getParameter("message"));
   }
   else{
	   out.print("<table border='1'><tr><th>DONATIONID</th><th>DONORNAME</th><th>AMOUNT</th><th>DONATIONTYPE</th><th>DONATIONDATE</th><th>REMARKS</th><tr>");
	   for(DonationBean bean:list){
		  out.print("<tr>");
		  out.print("<td>"+bean.getDonationId()+"</td>");
		  out.print("<td>"+bean.getDonorName()+"</td>");
		  out.print("<td>"+bean.getAmount()+"</td>");
		  out.print("<td>"+bean.getDonationType()+"</td>");
		  out.print("<td>"+bean.getDonationDate()+"</td>");
		  out.print("<td>"+bean.getRemarks()+"</td>");
		  out.print("</tr>");
		   
      }
	   out.print("</table>");
   }
   %>
</body>
</html>
</body>
</html>