//write a java program for wrapper object to primitve datatype

class WCExample2
{
	public static void main(String args[])
	{
		Integer i = Integer.valueOf(10);
		
		byte b = i.byteValue();
		System.out.println(b);
		
		short s = i.shortValue();
		System.out.println(s);
		
		double d = i.doubleValue();
		System.out.println(d);
	}
}