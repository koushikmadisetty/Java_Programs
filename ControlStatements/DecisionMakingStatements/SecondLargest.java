//write a java program to find the second largest number

import java.util.Scanner;
class SecondLargest
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the First Number: ");
		int a = sc.nextInt();
		System.out.println("Enter the Second Number: ");
		int b = sc.nextInt();
		System.out.println("Enter the Third Number: ");
		int c = sc.nextInt();
		
		int second;
		if ((a>b && a<c) || (a<b && a>c))
			second = a;
		else if ((b>a && b<c) || (b<a && b>c))
			second = b;
		else
			second = c;
		
		System.out.println("Second Largest = " + second);
	}
}