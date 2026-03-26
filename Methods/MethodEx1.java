/* Write a java program to find square of a num using
   No return type with no arguments method
*/

import java.util.Scanner;
public class MethodEx1
{
	public static void main(String args[])
	{
		square();
	}
	public static void square()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int a = sc.nextInt();
		
		int s = a * a;
		System.out.println("Square of " + a + " is : " +s);
		
	}
}