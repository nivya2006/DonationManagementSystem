package com.wipro.donation.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.eclipse.jdt.core.compiler.InvalidInputException;

import com.wipro.donation.bean.DonationBean;
import com.wipro.donation.service.Administrator;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	Administrator admin=new Administrator();
	RequestDispatcher rd;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation=request.getParameter("operation");
		if(operation.equals("newRecord")) {
			String res="";
			try {
				res=addRecord(request);
			} catch (ParseException | InvalidInputException | SQLException e) {
				e.printStackTrace();
			}
			if(res.equals("SUCCESS")) {
				response.sendRedirect("success.html");
			}
			else
				response.sendRedirect("error.html");
		}
		else if(operation.equals("viewRecord")) {
			DonationBean bean=null;
			try {
				bean=viewRecord(request);
			} catch (ParseException | SQLException e) {
				e.printStackTrace();
			}
				request.setAttribute("message", "No matching records exists! Please try again!");
				request.setAttribute("bean", bean);
			    rd=request.getRequestDispatcher("/displayDonation.jsp");
			    rd.forward(request, response);
		}
		else if(operation.equals("viewAllRecords")) {
			List<DonationBean> list=new ArrayList<>();
			try {
				list=viewAllRecords(request);
			} catch (SQLException e) {
				e.printStackTrace();
			}
				request.setAttribute("message", "No records available!");
				request.setAttribute("list", list);
			    rd=request.getRequestDispatcher("/displayAllDonations.jsp");
			    rd.forward(request, response);
		}
	}
	public String addRecord(HttpServletRequest request) throws ParseException,InvalidInputException,SQLException {
		String donorName=request.getParameter("donorName");
		Double amount=Double.parseDouble(request.getParameter("amount"));
		String donationType=request.getParameter("donationType");
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		Date date = formatter.parse(request.getParameter("date"));
		String remarks=request.getParameter("remarks");
		DonationBean bean=new DonationBean();
		bean.setDonorName(donorName);
		bean.setAmount(amount);
		bean.setDonationType(donationType);
		bean.setDonationDate(date);
		bean.setRemarks(remarks);
		String res=admin.addRecord(bean);
		return res;
	}
	public DonationBean viewRecord(HttpServletRequest request) throws ParseException, SQLException {
		String donorName=request.getParameter("donorName");
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		Date date = formatter.parse(request.getParameter("date"));
		DonationBean bean=admin.viewRecord(donorName,date);
		return bean;
	}
	public List<DonationBean> viewAllRecords(HttpServletRequest request) throws SQLException{
		List<DonationBean> list=admin.viewAllRecords();
		return list;
	}

}
