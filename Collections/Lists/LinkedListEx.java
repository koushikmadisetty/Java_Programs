//write a java program for linked List

import java.util.*;
class LinkedListEx
{
	public static void main(String args[])
	{
		LinkedList ll = new LinkedList();
		ll.add("one");
		ll.add("two");
		ll.add("three");
		
		System.out.println(ll);
		
		ll.add("four");
		
		System.out.println(ll);
		
		ll.remove("three");
		System.out.println(ll);
		
		ll.addFirst("Zero");
		ll.addLast("Infinity");
		System.out.println(ll);
		
		System.out.println(ll.getFirst());
		System.out.println(ll.getLast());
		
		ll.removeFirst();
		ll.removeLast();
		
		System.out.println(ll);
	}
}