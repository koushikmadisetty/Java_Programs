// Write a java program with multiple catch blocks

class MultipleCatchEx2
{
	public static void main(String args[])
	{
		try
		{
			//System.out.println(10/0);
			int arr[] = null;
			System.out.println(arr[0]);
		}
		catch (ArithmeticException ae)
		{
			System.out.println("From AE");
		}
		catch (RuntimeException re)
		{
			System.out.println("From RE");
		}
		catch (Exception e)
		{
			System.out.println("From E");
		}
	}
}