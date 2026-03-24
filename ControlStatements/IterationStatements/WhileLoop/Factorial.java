// Write a java program to find the factorial of a number by using while loop

import java.util.Scanner;
public class Factorial
{
	public static void main(String args[])
	{
		Scanner sc = new  Scanner(System.in);
		System.out.print("Enter the number for factorial : ");
		int n = sc.nextInt();
		
		int i = 1,fact = 1;
		while (i<=n)
		{
			fact *= i;
			i++;
		}
		System.out.println("Factorial of "+n+" is : " +fact);
	}
}