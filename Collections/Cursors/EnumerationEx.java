//Write a java program on vector enumeration

import java.util.*;
class EnumerationEx
{
	public static void main(String args[])
	{
		Vector v = new Vector();
		for(int i = 1; i<=10;i++)
		{
			v.add(i);
		}
		Enumeration e = v.elements();
		while(e.hasMoreElements())
		{
			Integer i = (Integer)e.nextElement();
			System.out.println(i);
		}
	}
}