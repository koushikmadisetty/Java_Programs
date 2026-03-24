// Write a java program to find the factorial of a given number using do while loop

import java.util.Scanner;
class FactorialNum
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		int i = 1,fact = 1;
		
		do
		{
			fact *= i;
			i++;
		}
		while (i<=n);
		System.out.println("Factorial of " + n + " is : " + fact);
	}
}