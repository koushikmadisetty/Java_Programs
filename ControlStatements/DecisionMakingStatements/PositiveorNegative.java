// write a java program to find the given Number is negative or positive

import java.util.Scanner;
class PositiveorNegative
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		
		if(n == 0)
			System.out.println( "It is a not a Positive or Negative Number ");
		else if(n > 0)
			System.out.println( n + " is a Positive Number ");
		else 
			System.out.println( n + " is a Negative Number "); 
	}
}