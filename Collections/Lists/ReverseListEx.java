// Write a java program for reverse the list 

import java.util.*;
class ReverseListEx
{
	public static void main(String args[])
	{
		List<String> list = Arrays.asList("this","is","java","class");
		Collections.reverse(list);
		System.out.print(list);
	}
}