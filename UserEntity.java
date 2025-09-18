package com.java.swing.jdbc;

public class UserEntity {

	
	public int rolNum; 
	public String stuName;
	public String stuClass; 
	public String stuAddress;
	public int marks;
	
	public UserEntity(int rolNum, String stuName, String stuClass, String stuAddress, int marks) {
		super();
		this.rolNum = rolNum;
		this.stuName = stuName;
		this.stuClass = stuClass;
		this.stuAddress = stuAddress;
		this.marks = marks;
	}

	public UserEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getRolNum() {
		return rolNum;
	}

	public void setRolNum(int rolNum) {
		this.rolNum = rolNum;
	}

	public String getStuName() {
		return stuName;
	}

	public void setStuName(String stuName) {
		this.stuName = stuName;
	}

	public String getStuClass() {
		return stuClass;
	}

	public void setStuClass(String stuClass) {
		this.stuClass = stuClass;
	}

	public String getStuAddress() {
		return stuAddress;
	}

	public void setStuAddress(String stuAddress) {
		this.stuAddress = stuAddress;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "UserEntity [rolNum=" + rolNum + ", stuName=" + stuName + ", stuClass=" + stuClass + ", stuAddress="
				+ stuAddress + ", marks=" + marks + "]";
	}
	
	

}
