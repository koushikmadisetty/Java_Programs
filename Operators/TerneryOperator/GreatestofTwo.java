//write a java program to find the greatest of two numbers

import java.util.Scanner;
class GreatestofTwo
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the First Number: ");
		int a = sc.nextInt();
		System.out.println("Enter the Second Number: ");
		int b = sc.nextInt();
		
		String str = (a > b) ? a + " is the Greatest" : b + " is the Greatest";
		System.out.println(str);
	}
}