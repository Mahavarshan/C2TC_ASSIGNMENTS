package com.mahavarshan.assignmentFive;

public class KingFisher implements AirFare {
 private int hours;
 private double costPerHour;
 public KingFisher(int hours, double costPerHour) {
	super();
	this.hours = hours;
	this.costPerHour = costPerHour;
}
 public double calculateAmount()
 {
	 return hours*costPerHour*4;
 }
}
