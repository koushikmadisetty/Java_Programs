//Write a java program on Vector Capacity and add elements

import java.util.*;
class VectorEx2
{
	public static void main(String args[])
	{
		Vector<Integer> v = new Vector<>();
		System.out.println(v.capacity());
		
		for(int i = 0; i<v.capacity();i++)
		{
			v.addElement(i);
		}
		System.out.println(v);  
		System.out.println(v.firstElement());
		System.out.println(v.lastElement());
		
		v.removeElement(5);
		System.out.println(v);
		
		v.removeAllElements();
		System.out.println(v);
		
	}
}