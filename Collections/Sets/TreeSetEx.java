//Write a java program for the TreeSet

import java.util.*;
class TreeSetEx
{
	public static void main(String args[])
	{
		TreeSet ts = new TreeSet();
		ts.add(5);
		ts.add(1);
		ts.add(10);
		ts.add(7);
		System.out.println(ts);
		
		ts.add(1);
		System.out.println(ts);
		ts.add("HI");
		System.out.println(ts);
	}
}