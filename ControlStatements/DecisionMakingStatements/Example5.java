// Write a java program for else if ladder

import java.util.Scanner;
public class Example5
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the option: ");
		int option = sc.nextInt();
		
		if(option == 100)
			System.out.println("It is Police Number");
		else if(option == 103)
			System.out.println("It is a Enquiry Number");
		else if(option == 108)
			System.out.println("It is a Ambulance Number");
		else if(option == 102)
			System.out.println("It is Fire Exstinguisher Number");
		else
			System.out.println("Invalid Option");
	}
}