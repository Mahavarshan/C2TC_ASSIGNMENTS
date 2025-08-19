package com.mahavarshan.assignment.employees;

public class Manager extends Employee{

	String Department;
	int experience;
	public Manager(String name, int empid, int salary, String Department)
	{
		super(name, empid, salary);
		this.Department=Department;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
}
