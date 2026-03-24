// Write a java program to display the natural Numbers using while loop

import java.util.Scanner;
public class NaturalNumbers
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Range of Natural Numbers: ");
		int range = sc.nextInt();
		
		int i = 1;
		while (i<=range)
		{
			System.out.println(i);
			i++;
		}
	}
}