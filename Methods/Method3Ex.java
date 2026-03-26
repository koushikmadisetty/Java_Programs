/*
	Write a java program to for square of a number using
	With return type no argument method	
*/

import java.util.Scanner;
public class Method3Ex
{
	public static void main(String args[])
	{
		int k = square();
		System.out.println("Square is : "+k);
	}
	public static int square()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int a = sc.nextInt();
		
		int s = a*a;
		return s;
	}
}