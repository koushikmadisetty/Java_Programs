// Write a java program to print the even Numbers upto given range

import java.util.Scanner;

public class EvenNumbers
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Range: ");
		int range = sc.nextInt();
		
		for(int i = 1; i<=range;i++)
		{
			if(i%2==0)
				System.out.print(i+" ");
		}
	}
}