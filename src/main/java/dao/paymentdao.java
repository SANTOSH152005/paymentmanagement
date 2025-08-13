package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


import models.payment;

public  class paymentdao {

	private Connection conn;

	public paymentdao(Connection conn) {
		super();
		this.conn = conn;
	}
	
	public boolean addpayment(payment p) {
		boolean f=false;
		try {
			String sql="insert into payment(paymentid,paymentamount,paymentmethod,paymentstatus) values(?,?,?,?)";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setLong(1, p.getPaymentid());
			pmst.setLong(2, p.getPaymentamount());
			pmst.setString(3, p.getPaymentmethod());
			pmst.setString(4, p.getPaymentstatus());
			int i=pmst.executeUpdate();
			if (i==1) {
				f=true;
			}
			pmst.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return f;
	}
	public  List<payment> getallPayment() {
	List<payment> li=new ArrayList<payment>();
	payment p = null;
	try {
		String sql="select * from payment ";
		PreparedStatement pmst=conn.prepareStatement(sql);
		ResultSet rs=pmst.executeQuery();
		while(rs.next()) {
			p = new payment();
			p.setPaymentid(rs.getLong("paymentid"));
			p.setPaymentamount(rs.getLong("paymentamount"));
			p.setPaymentmethod(rs.getString("paymentmethod"));
			p.setPaymentstatus(rs.getString("paymentstatus"));
			li.add(p);
		}
	}catch (Exception e) {
		e.printStackTrace();
	}
	return li;
}
	public payment getbyid(long paymentid) {
		payment p = null;
		try {
			String sql="select * from payment where paymentid=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setLong(1, paymentid);
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				p = new payment();
				p.setPaymentid(rs.getLong("paymentid"));
				p.setPaymentamount(rs.getLong("paymentamount"));
				p.setPaymentmethod(rs.getString("paymentmethod"));
				p.setPaymentstatus(rs.getString("paymentstatus"));
		}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return p;
		}
		public boolean deletepayment(long paymentid) {
			boolean f= false;
			try {
				String sql="delete from payment where paymentid=? ";
				PreparedStatement pmst=conn.prepareStatement(sql);
				pmst.setLong(1, paymentid);
				int i=pmst.executeUpdate();
				if(i==1) {
					f=true;
				}
				pmst.close();
			}
				
			 catch (Exception e) {
				e.printStackTrace();
			}
		return f;
	}
		public boolean updatepayment(payment p) {
			boolean f=false;
			try {
				String sql="update payment set paymentid=?,paymentamount=?,paymentmethod=?,paymentstatus=? where paymentid=?" ;
				PreparedStatement pmst =conn.prepareStatement(sql);
				pmst.setLong(1, p.getPaymentid());
				pmst.setLong(2, p.getPaymentamount());
				pmst.setString(3, p.getPaymentmethod());
				pmst.setString(4, p.getPaymentstatus());
				int i=pmst.executeUpdate();	
				if(i==1) {
					f=true;
				}
			} catch (Exception e) {
             e.printStackTrace();

		}
		return f;
	}
}

