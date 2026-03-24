// Write a java program for sum of digits using while loop

import java.util.Scanner;
public class SumofDigits
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Digits: ");
		int digits = sc.nextInt();
		int rem ;
		int sum =0;
		while (digits>0)
		{
			rem = digits%10;
			sum = rem+sum;
			digits /= 10;
		}
		System.out.println(sum);
	}
}