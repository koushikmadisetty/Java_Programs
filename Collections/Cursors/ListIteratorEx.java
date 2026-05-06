//Write a java program for the List Iterator

import java.util.*;
class ListIteratorEx
{
	public static void main(String args[])
	{
		ArrayList al = new ArrayList();
		al.add("nag");
		al.add("chiru");
		al.add("bala");
		al.add("Ramu");
		System.out.println(al);
		
		ListIterator litr = al.listIterator();
		//forward direction
		while(litr.hasNext())
		{
			String s = (String)litr.next();
			System.out.print(s+" ");
		}
		System.out.println();
		//backward direction
		while(litr.hasPrevious())
		{
			String s = (String)litr.previous();
			System.out.println(s+" ");
		}
	}
}