// Write a java program to add null in the collection

import java.util.*;
class ArraysAsListEx3
{
	public static void main(String args[])
	{
		List<Integer> list = Arrays.asList(8,1,5,7,3,null);
		
		System.out.println(list);
	}
}