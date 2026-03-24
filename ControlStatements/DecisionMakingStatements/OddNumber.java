// Write a java program to find the Number is odd using if - else condition

import java.util.Scanner;
class OddNumber
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = sc.nextInt();
		
		if(n%2!=0)
			System.out.println("Odd Number");
		else
			System.out.println("It is Not Odd Number");
	}
}