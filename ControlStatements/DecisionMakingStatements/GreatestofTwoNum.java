// Write a java Program to Find the Gretest of two numbers

import java.util.Scanner;
class GreatestofTwoNum
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first Number: ");
		int a = sc.nextInt();
		System.out.println("Enter the Second Number: ");
		int b = sc.nextInt();
		
		if(a>b)
			System.out.println(a + " is a Greatest Number");
		else
			System.out.println(b + " is a Greatest Number");
	}
}