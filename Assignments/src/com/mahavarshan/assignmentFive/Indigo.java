package com.mahavarshan.assignmentFive;

import lombok.Data;

@Data
public class Indigo implements AirFare{
 public Indigo(int hours, double costPerHour) {
		super();
		this.hours = hours;
		this.costPerHour = costPerHour;
	}

 private int hours;
 private double costPerHour;
 
 public double calculateAmount()
 {
	 return hours*costPerHour*8;
 }
}
