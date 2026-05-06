// Write a java program for various methods to display exception details

class ExceptionDetailsEx1
{
	public static void main(String args[])
	{
		try
		{
			System.out.println(10/0);
		}
		catch (ArithmeticException ae)
		{
			ae.printStackTrace();
			System.out.println("-----------------------------");
			System.out.println(ae.toString());
			System.out.println("-----------------------------");
			System.out.println(ae.getMessage());
		}
	}
}