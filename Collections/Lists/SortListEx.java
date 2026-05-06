// Write a java program to sort the list

import java.util.*;
class SortListEx
{
	public static void main(String args[])
	{
		List<String> list = Arrays.asList("dog","ball","elephant","apple","cat");
		Collections.sort(list);
		
		for(String s : list)
		{
			System.out.print(s+" ");
		}
	}
}