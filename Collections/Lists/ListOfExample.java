// Write a java program on ListOf in collections

import java.util.*;
class ListOfExample
{
	public static void main(String args[])
	{
		List<Integer> list = List.of(4,8,1,3,9,6);
		
		//list.add(1);
		//list.remove(8);
		//list.set(2,10);
		
		//adding , removing ,replacing and null are not acceptable in list.of method
		for(int i : list)
		{
			System.out.print(i+" ");
		}
	}
}