package com.mahavarshan.assignment.utilities;
import com.mahavarshan.assignment.employees.*;
public class EmployeeUtility {

	public static void printEmployeeDetails(Employee emp)
	{
		System.out.println("Employee ID: " + emp.getEmpid());
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: " + emp.getSalary());
	}
}
