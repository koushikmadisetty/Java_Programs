// Write a java program for the Arrays.asList and replace element

import java.util.*;
class ArraysAsListEx2
{
	public static void main(String args[])
	{
		List<Integer> list = Arrays.asList(8,4,7,3,9,1,null);
		
		for(int i : list)
		{
			System.out.print(i+" ");
		}
		System.out.println();
		list.set(2,10);
		for(int i : list)
		{
			System.out.print(i+" ");
		}
	}
}