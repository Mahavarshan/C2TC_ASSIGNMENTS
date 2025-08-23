package com.mahavarshan.assignment3.inheritance;

public class Executor {
	public static void main(String args[])
	{
		Library lib= new Library();
		Item it= new Book(102,"hello World","james gold");
		lib.addItem(it);
		it= new Magazine(101,"Programming Easy",11234);
		lib.addItem(it);
		lib.showitems();
	}
}
