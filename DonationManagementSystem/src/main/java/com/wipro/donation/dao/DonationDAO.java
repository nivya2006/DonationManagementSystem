package com.wipro.donation.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.wipro.donation.bean.DonationBean;
import com.wipro.donation.util.DBUtil;

public class DonationDAO {
	Connection con = DBUtil.getDBConnection();
	PreparedStatement ps;
	ResultSet rs;
	public String createRecord(DonationBean bean) {
		try {
			ps=con.prepareStatement("insert into DONATION_TB values(?,?,?,?,?,?)");
			ps.setString(1, bean.getDonationId());
			ps.setString(2, bean.getDonorName());
			ps.setDouble(3, bean.getAmount());
			ps.setString(4, bean.getDonationType());
			ps.setDate(5, new java.sql.Date( bean.getDonationDate().getTime()));
			ps.setString(6, bean.getRemarks());
			int row=ps.executeUpdate();
			if(row >=1) {
				return bean.getDonationId();
			}
			return "FAIL";
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	public DonationBean fetchRecord(String donorName,Date donationDate) throws SQLException {
		ps=con.prepareStatement("select * from DONATION_TB where DONORNAME=? AND DONATIONDATE=?");
		ps.setString(1, donorName);
		ps.setDate(2, new java.sql.Date( donationDate.getTime()));
		rs=ps.executeQuery();
		DonationBean bean=new DonationBean();
		if(rs.next()) {
			bean.setDonationId(rs.getString(1));
			bean.setDonorName(donorName);
			bean.setAmount(rs.getDouble(3));
			bean.setDonationType(rs.getString(4));
			bean.setDonationDate(rs.getDate(5));
			bean.setRemarks(rs.getString(6));
			return bean;
		}
		return null;
	}
	public String generateDonationID(String	donorName, Date	donationDate) throws SQLException {
		DateFormat f = new SimpleDateFormat("yyyyMMdd");
		String temp = f.format(donationDate);
		String num="";
			ps=con.prepareStatement("select DONATION_SEQ.NEXTVAL from dual");
			rs=ps.executeQuery();
			if(rs.next()) {
				num=rs.getString(1);
			}
			return temp+donorName.substring(0,2).toUpperCase()+num;
	}
	public boolean recordExists(String donorName, Date donationDate) throws SQLException {
		DonationBean bean=fetchRecord(donorName,donationDate);
		if(bean==null) return false;
		return true;
	}
	public List<DonationBean> fetchAllRecords() throws SQLException{
		List<DonationBean> list=new ArrayList<>();
		ps=con.prepareStatement("select * from DONATION_TB");
		rs=ps.executeQuery();
		while(rs.next()) {
			DonationBean bean=new DonationBean();
				bean.setDonationId(rs.getString(1));
				bean.setDonorName(rs.getString(2));
				bean.setAmount(rs.getDouble(3));
				bean.setDonationType(rs.getString(4));
				bean.setDonationDate(rs.getDate(5));
				bean.setRemarks(rs.getString(6));
				list.add(bean);
		}
		return list;
	}
}
