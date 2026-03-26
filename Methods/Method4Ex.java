/* 
	Write a java program for square of a number
	With return type with arguments
*/

import java.util.Scanner;
public class Method4Ex
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Numbers: ");
		int a = sc.nextInt();
		System.out.println("Square of " +a +" is :"+square(a));
	}
	public static int square(int a)
	{
		int s = a*a;
		return s;
	}
}