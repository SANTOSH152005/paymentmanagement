package models;

public class payment {

	private long paymentid;
	private long paymentamount;
	private String paymentmethod;
	private String paymentstatus;

	public long getPaymentid() {
		return paymentid;
	}

	public void setPaymentid(long paymentid) {
		this.paymentid = paymentid;
	}

	public long getPaymentamount() {
		return paymentamount;
	}

	public void setPaymentamount(long paymentamount) {
		this.paymentamount = paymentamount;
	}

	public String getPaymentmethod() {
		return paymentmethod;
	}

	public void setPaymentmethod(String paymentmethod) {
		this.paymentmethod = paymentmethod;
	}

	public String getPaymentstatus() {
		return paymentstatus;
	}

	public void setPaymentstatus(String paymentstatus) {
		this.paymentstatus = paymentstatus;
	}

	public payment(long paymentid, long paymentamount, String paymentmethod, String paymentstatus) {
		super();
		this.paymentid = paymentid;
		this.paymentamount = paymentamount;
		this.paymentmethod = paymentmethod;
		this.paymentstatus = paymentstatus;
	}

	public payment() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "payment [paymentid=" + paymentid + ", paymentamount=" + paymentamount + ", paymentmethod="
				+ paymentmethod + ", paymentstatus=" + paymentstatus + ", getPaymentid()=" + getPaymentid()
				+ ", getPaymentamount()=" + getPaymentamount() + ", getPaymentmethod()=" + getPaymentmethod()
				+ ", getPaymentstatus()=" + getPaymentstatus() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

	
}
