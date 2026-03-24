/*
Jhon wants to buy new shoes. He visited to big showroom to buy pair of shoes. 
But he has a myth that if shoe price divisible by 3 and divisible by 5 then only
Jhon can Buy the show. Write a java program to display jhon can buy the shoe or not.
*/

import java.util.Scanner;
public class TrickyProblem
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the price of the Shoe: ");
		int price = sc.nextInt();
		
		if(price % 3 == 0 && price % 5 == 0)
			System.out.println("Jhon can buy the shoe.");
		else 
			System.out.println("Jhon cannot buy the Shoe.");
	}
}