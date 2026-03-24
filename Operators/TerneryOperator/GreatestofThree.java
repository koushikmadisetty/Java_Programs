//Write a java program to find the greatest of three numbers

import java.util.Scanner;
class GreatestofThree
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the First Number: ");
		int a = sc.nextInt();//5
		System.out.println("Enter the Second Number: ");
		int b = sc.nextInt();//15
		System.out.println("Enter the Thrid Number: ");
		int c = sc.nextInt();//20
		
		int max = (a > b) ? ((a > c) ? a : c) : ((b > c) ? b : c);
		System.out.println(max + " is Greatest");
	}
}