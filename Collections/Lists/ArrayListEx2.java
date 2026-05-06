//Write a java program on arrayList methods

import java.util.*;
class ArrayListEx2
{
	public static void main(String args[])
	{
		ArrayList<String> al = new ArrayList();
		al.add("one");
		al.add("two");
		al.add("three");
		System.out.println(al);
		
		System.out.println(al.isEmpty());
		
		System.out.println(al.contains("two"));
		
		al.remove("three");
		System.out.println(al);
		
		al.clear();
		System.out.println(al);
	}
}