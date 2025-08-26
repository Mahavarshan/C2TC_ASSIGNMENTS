package com.mahavarshan.assignmentFive;
import lombok.Data;
@Data
public class AirIndia implements AirFare {

	private int hours;
	private double costPerHour;
	
	public double calculateAmount()
	{
		return hours*costPerHour;
	}

	public AirIndia(int hours, int costPerHour) {
		// TODO Auto-generated constructor stub
		this.hours= hours;
		this.costPerHour= costPerHour;
	}
}
