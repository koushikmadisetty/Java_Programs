// Write a java program to find the tables of given number upto given range using while loop.

import java.util.Scanner;
public class Tables
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int  n = sc.nextInt();
		System.out.println("Enter the Range: ");
		int range = sc.nextInt();
		
		int i = 1;
		while (i <= range)
		{
			System.out.println(n +" x "+ i +" = "+ n*i);
			i++;
		}
	}
}

