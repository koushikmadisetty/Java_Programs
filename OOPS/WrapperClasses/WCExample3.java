// Write a java program to convert string to primitive type or wrapper object

class WCExample3
{
	public static void main(String args[])
	{
		String s = "100";
		
		int i = Integer.parseInt(s);
		System.out.println(i);
		
		long l = Long.parseLong(s);
		System.out.println(l);
		
		float f = Float.parseFloat(s);
		System.out.println(f);
	}
}