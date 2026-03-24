// Write a java program to print the natural numbers upto given range using for loop

import java.util.Scanner;

public class NaturalNumbers
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Range: ");
		int range = sc.nextInt();
		
		for(int i = 1; i<=range;i++)
		{
			System.out.print(i+" ");
		}
	}
}