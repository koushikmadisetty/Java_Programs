// Write a java program to find the Nth element of Fibinocci Series

import java.util.Scanner;
public class NthElementFibinocciSeries
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		
		System.out.println(fib(n));
	}
	public static int fib(int n)
	{
		if(n==0||n==1)
			return 0;
		if(n==2)
			return 1;
		
		return fib(n-1)+fib(n-2);
	}
}