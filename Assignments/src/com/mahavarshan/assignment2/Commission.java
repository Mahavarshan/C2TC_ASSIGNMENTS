package com.mahavarshan.assignment2;
import java.util.*;
public class Commission {
	
	private String name;
	private int salesAmount ;
	private double commission;
	
	
	Scanner sc = new Scanner(System.in);

	public void getInfo()
	{
		System.out.println("Enter the name: ");
		name=sc.next();
		System.out.println("Enter the sales amount: ");
		salesAmount=sc.nextInt();
	}
	public void calculateComission()
	{
		   if (salesAmount >= 100000) {
	            commission = salesAmount * 0.10;
	        } else if (salesAmount >= 50000) {
	            commission = salesAmount * 0.05;
	        } else if (salesAmount >= 30000) {
	            commission = salesAmount * 0.03;
	        } else {
	            commission = 0;
	        }
	}
	public void displayDetails()
	{
		System.out.println("Name: "+name);
		System.out.println("Sales Amount: "+salesAmount);
		System.out.println("Commission: "+commission);
		
	}
}
