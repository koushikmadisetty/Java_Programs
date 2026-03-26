
/* Write a java program square of a number using the 
	No return type with argumnents 	
*/

import java.util.Scanner;
public class Method2Ex
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Numbers: ");
		int a = sc.nextInt();
		
		//caller method
		square(a);
	}
	//callie method
	public static void square(int a)
	{
		int s = a*a;
		System.out.println("Square of " + a + " is: "+s);
	}
}