// Write a java program for sum of two binary numbers

import java.util.Scanner;
class SumofBinaryNumbers
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the first Binary Number:");
		String binary1 = sc.next();
		
		System.out.println("Enter the second Binary Number:");
		String binary2 = sc.next();
		
		//covert binary to decimal number
		int a = Integer.parseInt(binary1,2);
		int b = Integer.parseInt(binary2,2);
		
		int c = a + b;
		String result = Integer.toBinaryString(c);
		System.out.println(result);
	}
}