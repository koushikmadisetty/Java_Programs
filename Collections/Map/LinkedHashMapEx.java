//Write a java program for Linkedhashmap

import java.util.*;
class LinkedHashMapEx
{
	public static void main(String args[])
	{
		LinkedHashMap lhm = new LinkedHashMap();
		lhm.put(3,"three");
		lhm.put(10,"ten");
		lhm.put(1,"one");
		lhm.put(5,"five");
		System.out.println(lhm);
		
		lhm.put(1,"gogo");
		System.out.println(lhm);
		
		lhm.put("six",6);
		System.out.println(lhm);
		
		lhm.put(null,null);
		System.out.println(lhm);
	}
}