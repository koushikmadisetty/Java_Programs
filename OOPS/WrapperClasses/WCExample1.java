// Write a java program for the Wrapper class

class WCExample1
{
	public static void main(String args[])
	{
		Integer i1 = Integer.valueOf(10);
		System.out.println(i1);
		Integer i2 = Integer.valueOf("20");
		System.out.println(i2);
		
		Boolean b1 = Boolean.valueOf(true);
		System.out.println(b1);
		Boolean b2 = Boolean.valueOf("false");
		System.out.println(b2);
		
		Character c = Character.valueOf('A');
		System.out.println(c);
		
		int a = 10;
		Integer i = Integer.valueOf(a);
		System.out.println(i);
	}
}