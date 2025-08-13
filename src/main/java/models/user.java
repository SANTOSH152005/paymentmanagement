package models;

public class user {

	private long paymentid;
	private  String username;
	private String usermobleno;
	private String useremail;										;
	private String useraddress;
	public long getPaymentid() {
		return paymentid;
	}
	public void setPaymentid(long paymentid) {
		this.paymentid = paymentid;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getUsermobleno() {
		return usermobleno;
	}
	public void setUsermobleno(String usermobleno) {
		this.usermobleno = usermobleno;
	}
	public String getUseremail() {
		return useremail;
	}
	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}
	public String getUseraddress() {
		return useraddress;
	}
	public void setUseraddress(String useraddress) {
		this.useraddress = useraddress;
	}
	
}
