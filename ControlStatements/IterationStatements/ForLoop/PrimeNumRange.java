// Write a java program to print the prime numbers upto range using for loop

import java.util.Scanner;
public class PrimeNumRange
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range : ");
		int range = sc.nextInt();
		
		
		
		for(int n = 2; n<=range;n++)
		{
			boolean flag = true;
			for(int i = 2; i<=n/2; i++)
			{
				if(n%i==0)
				{
					flag = false;
					break;
				}
			}
			if(flag == true)
				System.out.print(n + " ");
		}
	}
}