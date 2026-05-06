//Write a java program to display distinct elements from given array

import java.util.*;
class DistinctElementsEx
{
	public static void main(String args[])
	{
		int[] arr = {1,2,2,4,4,4,4,3,3,3};
		Set<Integer> set = new LinkedHashSet<>();
		
		for(int i : arr)
		{
			set.add(i);
		}
		System.out.println(set);
	}
}