//Write a java program to make list synchronnized

import java.util.*;
class SynchronizedListEx
{
	public static void main(String args[])
	{
		List<Integer> list = List.of(7,9,1,5,2,4);
		List<Integer> newList = Collections.synchronizedList(list);
		System.out.print(newList);
	}
}