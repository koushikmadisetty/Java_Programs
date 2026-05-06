// Write a java program to reverse the String using collections method

import java.util.*;
class ReverseListEx2
{
	public static void main(String args[])
	{
		String s = "This is java class ";
		List<String> list = Arrays.asList(s.split(" "));
		Collections.reverse(list);
		System.out.print(list);
		
	}
}