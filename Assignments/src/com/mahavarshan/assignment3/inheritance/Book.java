package com.mahavarshan.assignment3.inheritance;

public class Book extends Item{
	private String author;
	
	public Book(int id, String title,String author)
	{
		super(id,title);
		this.author=author;
	}
	
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public void displayInfo()
	{
		super.displayInfo();
		System.out.println(", Author: "+author);
		
	}
	

}
