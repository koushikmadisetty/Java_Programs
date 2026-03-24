// Write a java program to find the given number is palindrome or not using while loop

import java.util.Scanner;
public class Palindrome
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		int temp = n;
		int rev = 0;
		int rem;
		while (n>0)
		{
			rem = n %10;
			rev = rev * 10 + rem;
			n /= 10;
		}
		if(temp == rev)
			System.out.println("It is a Palindrome Number");
		else
			System.out.println("It is not a Palindrome Number");
	}
}