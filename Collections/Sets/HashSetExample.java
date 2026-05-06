//Write a java program to insert the elements in hashSets

import java.util.*;
class HashSetExample
{
	public static void main(String args[])
	{
		HashSet hs = new HashSet();
		hs.add("one");
		hs.add("nine");
		hs.add("six");
		hs.add("four");
		
		System.out.println(hs);
		hs.add("one");
		System.out.println(hs);
		hs.add(10);
		System.out.println(hs);
		hs.add(null);
		System.out.println(hs);
	}
}