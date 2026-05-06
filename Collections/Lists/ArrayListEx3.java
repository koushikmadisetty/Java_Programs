//Write a java program on list and arrayList

import java.util.*;
class ArrayListEx3
{
	public static void main(String args[])
	{
		List<String> list = new ArrayList<>();
		list.add("one");
		list.add("two");
		list.add("three");
		
		for(int i = 0; i<list.size();i++)
		{
			System.out.print(list.get(i)+" ");
		}
	}
}