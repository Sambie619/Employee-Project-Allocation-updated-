package com.model;

public class Allocation {
	private int id;
    private String empName;
    private String projName;
    private int hours;
	public Allocation(int id, String empName, String projName, int hours) {
		this.id = id;
		this.empName = empName;
		this.projName = projName;
		this.hours = hours;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getProjName() {
		return projName;
	}
	public void setProjName(String projName) {
		this.projName = projName;
	}
	public int getHours() {
		return hours;
	}
	public void setHours(int hours) {
		this.hours = hours;
	}
	
    
}