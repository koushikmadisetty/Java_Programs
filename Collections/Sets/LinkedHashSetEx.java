//Write a java program to insert the elements in LinkedHashSets

import java.util.*;
class LinkedHashSetEx
{
	public static void main(String args[])
	{
		LinkedHashSet lhs = new LinkedHashSet();
		lhs.add("one");
		lhs.add("nine");
		lhs.add("six");
		lhs.add("four");
		
		System.out.println(lhs);
		lhs.add("one");
		System.out.println(lhs);
		lhs.add(10);
		System.out.println(lhs);
		lhs.add(null);
		System.out.println(lhs);
	}
}