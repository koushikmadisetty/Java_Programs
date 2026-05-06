// Write a java program for finally block

class FinallyBlockEx
{
	public static void main(String args[])
	{
		try
		{
			System.out.println("try-block");
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			System.out.println("finally-block");
		}
	}
}