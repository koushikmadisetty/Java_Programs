// Write a java program on Arrays.asList 

import java.util.*;
class ArraysAsListEx
{
	public static void main(String args[])
	{
		List<Integer> list = Arrays.asList(8,4,6,2,5,1);
		
		for(int i : list)
		{
			System.out.print(i+" ");
		}
	}
}