//Write a Java program to accept array elements and display them?

import java.util.Scanner;
public class ArrayElements
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array: ");
		int size = sc.nextInt();
		int[] arr = new int[size];
		
		for(int i =0; i<arr.length;i++)
		{
			System.out.print("Enter the elements : ");
			arr[i] = sc.nextInt();
		}
		for(int i =0; i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
			
		}
		System.out.println(arr.toString());
	}
}