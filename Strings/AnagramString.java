// Write a java program to check the given string is anagram or not

import java.util.Arrays;
class AnagramString
{
	public static void main(String args[])
	{
		String s1 = "silent";
		String s2 = "listen";
		
		char[] carr1 = s1.toCharArray();
		char[] carr2 = s2.toCharArray();
		
		Arrays.sort(carr1);
		Arrays.sort(carr2);
		
		s1 = new String(carr1);
		s2 = new String(carr2);
		
		if(s1.equals(s2))
			System.out.println("it is an Anagram");
		else
			System.out.println("it is not an Anagram");
	}
}