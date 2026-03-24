// Write a java program to find the GCD of two numbers

import java.util.Scanner;
class GCDofTwoNumbers
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the First Number: ");
		int a = sc.nextInt();
		System.out.println("Enter the Second Number: ");
		int b = sc.nextInt();
		int gcd = 0; 
		
		for (int i = 1;i<=a && i<=b;i++)
		{
			if(a%i == 0 && b % i==0)
			{
				gcd = i;
			}
		}
		System.out.println("GCD of "+ a +" & "+ b + " is " + gcd); 
	}
}