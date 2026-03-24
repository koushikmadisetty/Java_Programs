// write a java program to verity the person is eligible to vote or not

import java.util.Scanner;
class VoteEligible
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age of a person: ");
		int age = sc.nextInt();
		
		if(age >= 18)
			System.out.println("Eligible to vote");
		else 
			System.out.println("Not Eligible to vote");
	}
}