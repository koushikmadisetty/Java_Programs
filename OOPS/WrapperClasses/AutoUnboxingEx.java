// Write a java program for auto unboxing

class AutoUnboxingEx
{
	public static void main(String args[])
	{
		Integer i = Integer.valueOf(100);
		
		int a = i;
		System.out.println(a);// same datatype int and Integer so converted
	}
}