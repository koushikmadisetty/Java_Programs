//Write a java program for adding all elements present in linked list 2 in linked list 1

import java.util.*;
class LinkedListEx2sss
{
	public static void main(String args[])
	{
		LinkedList ll = new LinkedList();
		ll.add("one");
		ll.add("two");
		ll.add("three");
		
		System.out.println(ll);
		
		LinkedList ll2 = new LinkedList();
		ll2.add("raja");
		
		System.out.println(ll2);
		
		ll2.addAll(ll);
		System.out.println(ll2);
		
		System.out.println(ll2.containsAll(ll));
		
		ll2.removeAll(ll);
		
		System.out.println(ll2);
	}
}