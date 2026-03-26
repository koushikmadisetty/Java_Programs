/*
	Write a java program for sum of two numbers using 
	with return type no arguments
*/

import java.util.Scanner;
public class Method3
{
	public static void main(String args[])
	{
		int k = sum();
		System.out.println("sum of two numbers is : "+k);
	}
	public static int sum()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the numbers: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		int c = a + b;
		
		return c;
	}
}