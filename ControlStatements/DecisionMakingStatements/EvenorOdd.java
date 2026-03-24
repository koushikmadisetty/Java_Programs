// Write a java program to find the Number is even or odd using if - else condition

import java.util.Scanner;
class EvenorOdd
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = sc.nextInt();
		
		if(n%2==0)
			System.out.println("Even Number");
		else
			System.out.println("Odd Number");
	}
}