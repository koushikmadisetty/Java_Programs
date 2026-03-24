/* Write a java program to find the given number is 
	positive or negative using nested if stmt */
	
import java.util.Scanner;
public class PositiveorNeagative2
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		
		if (n != 0)
		{
			if (n > 0)
			{
				System.out.println("It is a positive Number");
			}else
				System.out.println("It is a negative Number");
		}else
			System.out.println("It is a Zero");
	}
}