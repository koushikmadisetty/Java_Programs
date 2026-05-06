// Write a java program to sort the string
import java.util.Arrays;
class SortStringEx
{
	public static void main(String args[])
	{
		String s = "daebc";
		char[] carr = s.toCharArray();
		Arrays.sort(carr);
		String s1 = new String(carr);
		System.out.println(carr);
	}
}