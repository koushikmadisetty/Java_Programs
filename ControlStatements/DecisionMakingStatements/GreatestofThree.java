//write a java program to find the greatest of three numbers

import java.util.Scanner;
class GreatestofThree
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
		
		if(a>b && a>c)
			System.out.println(a + " is the Greatest Number");
		else if(b>a && b>c)
			System.out.println(b + " is the Greatest Number");
		else 
			System.out.println(c + " is the Greatest Number");
	}
}