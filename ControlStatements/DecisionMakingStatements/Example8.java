//Write a java program for nested if

public class Example8
{
	public static void main(String args[])
	{
		System.out.println("stmt1");
		if(5>20)
		{
			System.out.println("stmt2");
			if(true)
			{
				System.out.println("stmt3");
			}
			System.out.println("stmt5");
		}
		System.out.println("stmt6");
	}
}