// Write a java program to find the Number is amstrong Number or not using the while loop

import java.util.Scanner;
public class AmstrongNumber
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int digits = sc.nextInt();
		int temp = digits;
		int sum = 0,rem;
		while (digits > 0)
		{ 
			rem = digits % 10;
			sum = sum + (int)Math.pow(rem,3);
			digits /= 10;
		}
		if(temp == sum)
			System.out.println("Amstrong Number");
		else
			System.out.println("Not Amstrong Number");
	}
}