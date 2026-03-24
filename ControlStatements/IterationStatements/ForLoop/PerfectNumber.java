// write a java program to find given is a perfect number or not
// sum of division = given number is called perfect number

import java.util.Scanner;
class PerfectNumber
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		
		int n = sc.nextInt();
		
		int sum = 0;
		for(int i = 1;i<n;i++)
		{
			if(n%i==0)
			{
				sum = sum + i;
			}
		}
		if(n == sum)
			System.out.println("It is a Perfect Number");
		else 
			System.out.println("It is not a Perfect Number");
	}
}