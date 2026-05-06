//write a java program for intersect elements

import java.util.*;
class IntersectEleEx
{
	public static void main(String args[])
	{
		ArrayList<String> list1 = new ArrayList<>();
		list1.add("css");
		list1.add("java");
		list1.add("html");
		list1.add("oracel");
		list1.add("js");
		
		ArrayList<String> list2 = new ArrayList<>();
		list2.add("python");
		list2.add("mysql");
		list2.add("html");
		list2.add("css");
		list2.add("js");
		
		list1.retainAll(list2);
		System.out.println(list1);
	}
}