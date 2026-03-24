// Write a java program to print a 5 table using do while loop

import java.util.Scanner;
class Tables 
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		
		int i = 1;
		do
		{
			System.out.println( n + " x " + i +" = " + n*i  );
			i++;
		}
		while (i <= 10);
	}
}