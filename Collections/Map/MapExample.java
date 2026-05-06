//Write a java program for the map

import java.util.*;
class MapExample
{
	public static void main(String args[])
	{
		Map<Integer,String> map = Map.of(
											1,"One",
											2,"two",
											3,"three");
		System.out.println(map);
		
		for(Map.Entry<Integer,String> entry : map.entrySet())
		{
			System.out.println(entry.getKey()+"="+entry.getValue());
		}
		
		//only need keys
		Set set = map.keySet();
		System.out.println(set);
		
		//only values
		Collection c = map.values();
		System.out.println(c);
	}
}