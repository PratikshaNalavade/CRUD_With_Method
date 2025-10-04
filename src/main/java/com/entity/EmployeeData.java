package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EmployeeData {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int e_id;
	private String ename;
	private int salary;
	private String address;
	private long phone;

	
	public EmployeeData(){
		
	}
	
	

	public EmployeeData(int e_id, String ename, int salary, String address, long phone) {
		super();
		this.e_id = e_id;
		this.ename = ename;
		this.salary = salary;
		this.address = address;
		this.phone = phone;
	}



	public int getE_id() {
		return e_id;
	}
	public void setE_id(int e_id) {
		this.e_id = e_id;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	
	
	public long getPhone() {
		return phone;
	}



	public void setPhone(long phone) {
		this.phone = phone;
	}



	@Override
	public String toString() {
		return "EmployeeData [e_id=" + e_id + ", ename=" + ename + ", salary=" + salary + ", address=" + address
				+ ", phone=" + phone + "]";
	}



	
	
	
	

}
