//Write a java program for hashmap

import java.util.*;
class MapExample2
{
	public static void main(String args[])
	{
		HashMap hm = new HashMap();
		hm.put(3,"three");
		hm.put(10,"ten");
		hm.put(1,"one");
		hm.put(5,"five");
		System.out.println(hm);
		
		hm.put(1,"gogo");
		System.out.println(hm);
		
		hm.put("six",6);
		System.out.println(hm);
		
		hm.put(null,null);
		System.out.println(hm);
	}
}