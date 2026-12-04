package com.learning.entity;

public class Employee {
	private int id;
	private String name,gender;
	private int sallary;
	
	
	
	public Employee(int id, String name, int sallary) {
		super();
		this.id = id;
		this.name = name;
		this.sallary = sallary;
	}



	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	public Employee(int id, String name, String gender, int sallary) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.sallary = sallary;
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getSallary() {
		return sallary;
	}
	public void setSallary(int sallary) {
		this.sallary = sallary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", sallary=" + sallary + "]";
	}
	
	
	
	
	

}
