package com.mahavarshan.assignment.employees;

public class Developer extends Employee {

	String currentProject;
	int workExperience;
	public Developer(String name, int empid, int salary, String currentProject)
	{
		super(name, empid, salary);
		this.currentProject=currentProject;
	}
	public String getCurrentProject() {
		return currentProject;
	}
	public void setCurrentProject(String currentProject) {
		this.currentProject = currentProject;
	}
	public int getWorkExperience() {
		return workExperience;
	}
	public void setWorkExperience(int workExperience) {
		this.workExperience = workExperience;
	}
}
