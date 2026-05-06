//Write a java program for ArrayList Example

import java.util.*;
class ArrayListEx
{
	public static void main(String args[])
	{
		ArrayList al = new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		System.out.println(al);
		
		al.add(10);
		System.out.println(al);
		
		al.add("HI");
		System.out.println(al);
		
		al.add(null);
		System.out.println(al);
	}
}