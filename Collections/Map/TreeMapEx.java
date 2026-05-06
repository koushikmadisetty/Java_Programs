//Write a java program for tree map

import java.util.*;
class TreeMapEx
{
	public static void main(String args[])
	{
		TreeMap tm = new TreeMap();
		tm.put(5,"five");
		tm.put(1,"One");
		tm.put(10,"ten");
		System.out.println(tm);
		
		tm.put(1,"gogo");
		System.out.println(tm);
		
		/*tm.put("six",6);
		System.out.println(tm); RTE */ 
		
		tm.put(6,"null");
		System.out.println(tm);
	}
}