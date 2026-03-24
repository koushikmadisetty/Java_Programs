// Write a java program to find the number is even or odd

import java.util.Scanner;
class EvenorOdd2
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		
		if(n % 2 ==0)
			System.out.println("Even Number");
		else
			System.out.println("Odd Number");
	}
}