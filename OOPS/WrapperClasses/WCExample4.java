// Write a java program to convert wrapper object to string 

class WCExample4
{
	public static void main(String args[])
	{
		Integer i = Integer.valueOf(100);
		String s = i.toString();
		System.out.println(s);
		
		String s1 = Integer.toString(200);
		System.out.println(s1);
	}
}