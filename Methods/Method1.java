// Write a java program for no return type no argument method

import java.util.Scanner;
class Method1
{
	public static void main(String args[])
	{
		//caller method
		sum();
	}
	//callie method
	public static void sum()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the two Numbers: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = a + b;
		System.out.println("Sum of two numbers: " + c);
	}
}