//Write a java program to find the number is even or odd
import java.util.Scanner;

class EvenorOdd
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		
		String result = ((n&1)==0) ? "It is a even number " : "Number is odd Number";
		System.out.println(result);
	}
}