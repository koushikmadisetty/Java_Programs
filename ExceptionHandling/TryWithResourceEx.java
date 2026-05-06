// Write a java program for try with resource

import java.util.Scanner;
class TryWithResourceEx
{
	public static void main(String args[])
	{
		try(Scanner sc = new Scanner(System.in);) 
		{
			System.out.println("Enter the Name: ");
			String name = sc.next();
			System.out.println("Welcome "+ name);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}
}