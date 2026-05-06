// Write a java program for exception

class ExceptionEx5
{
	static
	{
		System.out.println("Static-block");
	}
	public static void main(String args[])
	{
		try
		{
			Class.forName("ExceptionEx5");
		}
		catch (ClassNotFoundException ce)
		{
			System.out.println("Exception Occured");
		}
	}
}