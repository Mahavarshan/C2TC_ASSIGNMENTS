package com.mahavarshan.assignment3.inheritance;

import java.util.*;

public class Library {
	private List<Item> items;
	
	public Library()
	{
		items= new ArrayList<>();
	}
	public void addItem(Item item)
	{
		items.add(item);
	}
	public void showitems()
	{
		for(Item i:items)
		{
			i.displayInfo();
			System.out.println("-------------------");
		}
	}

}
