//Write a java program for the Scanner class

import java.util.Scanner;
class ScannerClassEx
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name: ");
		String s = sc.next();
		System.out.println("Welcome : "+s);
	}
}