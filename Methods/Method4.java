/*
	Write a java program for sum of two numbers
	with return type with arguments
*/

import java.util.Scanner;
public class Method4
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Numbers: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		int k = sum(a,b);
		System.out.println("Sum of two Numbers is : "+k);
	}
	public static int sum(int a , int b)
	{
		int c = a + b;
		return c;
	}
}