// Write a java program to find given number is prime or not

import java.util.Scanner;
public class PrimeNumber
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		
		boolean flag = true;
		for(int i = 2; i<=n/2;i++)
		{
			if(n%i == 0)
			{
				flag = false;
				break;
			}
		}
		if(flag == true)
			System.out.println("It is a Prime Number");
		else
			System.out.println("It is not a Prime Number");
	}
}
