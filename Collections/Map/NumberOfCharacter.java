//Write a java program for the number of characters in String

import java.util.*;
class NumberOfCharacter
{
	public static void main(String args[])
	{
		String s = "java";
		char[] carr = s.toCharArray();
		
		Map<Character,Integer> map = new LinkedHashMap<>();
		
		for(char ch : carr)
		{
			if(map.containsKey(ch))
			{
				map.put(ch,map.get(ch)+1);
			}
			else
			{
				map.put(ch,1);
			}
		}
		System.out.println(map);
		for(Map.Entry<Character,Integer> entry : map.entrySet())
		{
			System.out.print(entry.getKey()+ "=" + entry.getValue()+" ");
		}
		
	}
}