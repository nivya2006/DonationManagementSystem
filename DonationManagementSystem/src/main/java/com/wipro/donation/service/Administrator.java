package com.wipro.donation.service;
import java.sql.SQLException;
import java.util.*;

import org.eclipse.jdt.core.compiler.InvalidInputException;

import com.wipro.donation.bean.DonationBean;
import com.wipro.donation.dao.DonationDAO;

public class Administrator {
      DonationDAO dao=new DonationDAO();
      public String addRecord(DonationBean bean) throws InvalidInputException, SQLException {
    	  if(bean !=null && bean.getDonorName()!=null && bean.getDonationType()!=null && bean.getDonationDate()!=null) {
    		  if(bean.getDonorName().length()>=2) {
    			  if(bean.getAmount()>0.0) {
    				  if(bean.getDonationType().length()>=2) {
    					  if(!dao.recordExists(bean.getDonorName(), bean.getDonationDate())) {
    						   String id=dao.generateDonationID(bean.getDonorName(), bean.getDonationDate());
    						   		bean.setDonationId(id);
    						   		String res=dao.createRecord(bean);
    						   		if(res.equals(id)) {
    						   			return "SUCCESS";
    						   		}
    						   		return res;
    					  }else {
    						  return "ALREADY EXISTS";
    					  }
    				  }else {
    					  return "INVALID DONATION TYPE";
    				  }
    			  }else {
    				  return "INVALLID AMOUNT";
    			  }
    		  }else {
    			  return "INVALID DONOR NAME";
    		  }
    	  }else {
    		  throw new InvalidInputException();
    	  }
      }
      public DonationBean viewRecord(String donorName, Date donationDate) throws SQLException {
    	  DonationBean bean=dao.fetchRecord(donorName, donationDate);
    	  return bean;
      }
      public List<DonationBean> viewAllRecords() throws SQLException{
    	   List<DonationBean> list=dao.fetchAllRecords();
    	   return list;
      }  
}
