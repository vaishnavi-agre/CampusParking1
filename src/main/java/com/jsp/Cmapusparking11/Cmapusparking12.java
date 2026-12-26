package com.jsp.Cmapusparking11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Cmapusparking12 {
	
	public static List<Integer> freeslots(
			int capacity,List<Integer>occupied)
	{
		
		List<Integer>free = new ArrayList<>();
		
		for(int i=1; i<=capacity;i++) {
			
			if(!occupied.contains(i))
			{
				free.add(i);
				
				
			}
			
		}
		return free;
	}
			public static void main(String[]args)
			{
				
				List<Integer>occupied = Arrays.asList(2,3,3,4);
				
				System.out.println(freeslots(6,occupied));
				
			}


}
