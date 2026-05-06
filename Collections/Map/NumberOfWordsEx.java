//Write a java program for the Number of words repeating

import java.util.*;
class NumberOfWordsEx
{
	public static void main(String args[])
	{
		String str = "this is is java java class";
		String[] sarr = str.split(" ");
		Map<String,Integer> map = new LinkedHashMap<>(); 
		
		for(String s: sarr)
		{
			if(map.containsKey(s))
			{
				map.put(s,map.get(s)+1);
			}
			else
			{
				map.put(s,1);
			}
		}
		System.out.println(map);
		
		for(Map.Entry<String,Integer> entry : map.entrySet())
		{
			System.out.println(entry.getKey()+" "+entry.getValue()+" ");
		}
	}
}