package com.springframework;

public class Student {

	private int sid;
	private String sname;
	private Address sAddress;
	
	public Student(int sid, String sname, Address sAddress) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.sAddress = sAddress;
	}
	
	
	public Student() {
	}


	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public Address getsAddress() {
		return sAddress;
	}
	public void setsAddress(Address sAddress) {
		this.sAddress = sAddress;
	}


	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sAddress=" + sAddress + "]";
	}
	
	
	
}


