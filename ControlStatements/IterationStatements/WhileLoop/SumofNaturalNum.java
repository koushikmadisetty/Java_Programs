// Write a java program to print sum of Natural Numbers using while loop

import java.util.Scanner;
public class SumofNaturalNum
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range: ");
		int range = sc.nextInt();
		
		int i = 1, sum = 0;
		
		while (i <= range)
		{
			sum += i;
			i++;
		}
		System.out.println("The Sum of " + range + " Natural Numbers is : " + sum); 
	}
}