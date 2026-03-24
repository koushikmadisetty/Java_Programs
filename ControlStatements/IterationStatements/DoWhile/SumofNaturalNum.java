// Write a java program to find the sum of natural Numbers

import java.util.Scanner;
public class SumofNaturalNum
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Range :");
		int range = sc.nextInt();
		
		int i = 1,sum = 0;
		do
		{

			sum+=i;
			i++;
		}
		while (i<=range);
		System.out.println("Sum of " +range+ " Natural Numbers is :" +sum); 
	}
}
