/* Write a java program sum of two numbers using the 
	No return type with argumnents 	
*/

import java.util.Scanner;
public class Method2
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Numbers: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		//caller method
		sum(a,b);
	}
	//callie method
	public static void sum(int a, int b)
	{
		int c = a+b;
		System.out.println("Sum of two Numbers: "+c);
	}
}