package com.mahavarshan.assignment3.inheritance;

public class Magazine extends Item {
	private int issuNumber;
	
	public Magazine(int id, String title, int issuNumber)
	{
		super(id,title);
		this.issuNumber=issuNumber;
	}

	public int getIssuNumber() {
		return issuNumber;
	}

	public void setIssuNumber(int issuNumber) {
		this.issuNumber = issuNumber;
	}
	public void displayInfo()
	{
		super.displayInfo();
		System.out.println(", issue Number: "+issuNumber);
	}

	

}
