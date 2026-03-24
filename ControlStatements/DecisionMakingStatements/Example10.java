// Write a java Program for the Switch Case

import java.util.Scanner;
public class Example10
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the option: ");
		int option = sc.nextInt();
		
		switch(option)
		{
			case 100 : System.out.println("It is police Number");
				break;
			case 102 : System.out.println("It is Fire Station Number");
				break;
			case 108 : System.out.println("It is a Emergency Number");
				break;
			default : System.out.println("Enter the Valid option");
		}
	}
}