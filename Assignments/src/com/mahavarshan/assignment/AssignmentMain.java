package com.mahavarshan.assignment;
import com.mahavarshan.assignment.employees.*;
import com.mahavarshan.assignment.utilities.*;

public class AssignmentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager mg= new Manager("Bob",100,120000,"sales");
		Developer dp= new Developer("Alice",101,110000,"Docs");
		 System.out.println("Manager Details");
	        EmployeeUtility.printEmployeeDetails(mg);
	        System.out.println("Department: " + mg.getDepartment());

	        System.out.println(" Developer Details");
	        EmployeeUtility.printEmployeeDetails(dp);
	        System.out.println("Current project:" + dp.getCurrentProject());

	}

}
