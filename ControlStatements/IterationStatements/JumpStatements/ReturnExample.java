// Write a java program for the return statement
import java.util.Scanner;
public class ReturnExample
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Option");
		int option = sc.nextInt();
		
		if(option == 100)
			System.out.println("it is a Police Station Number");
		else if(option == 102)
			System.out.println("It is a Fire Station Number");
		else if(option == 108)
			System.out.println("it is a Emergency Number");
		else
			return;
		
	}
}