package com.mahavarshan.assignmentFive;
import java.util.*;
public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your choice");
		System.out.println("enter 1 for Air India");
		System.out.println("enter 2 for KingFishers");
		System.out.println("enter 3 for Indigo");
		int n=sc.nextInt();
		System.out.println("ENter the no of Hours: ");
		int h= sc.nextInt();
		System.out.println("Enter cost per hour: ");
		int cp= sc.nextInt();
		double i=0;
		if(n==1)
		{
			AirFare ar= new AirIndia(h,cp);
			i=ar.calculateAmount();
		}
		else if(n==2)
		{
			AirFare ar= new KingFisher (h,cp);
			i=ar.calculateAmount();
		}
		else if(n==3)
		{
				AirFare ar= new Indigo (h,cp);
				i=ar.calculateAmount();
		}
		else
		{
			System.out.println("Enter a Valid input");
		}
		System.out.printf("%.2f",i);
	}

}
