// Write a java program to accept array elements and display them in matrix form

import java.util.Scanner;
public class ArrayDisplayEle
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the rows: ");
		int rows = sc.nextInt();
		
		System.out.println("Enter the columns: ");
		int cols = sc.nextInt();
		
		int arr[][] = new int[rows][cols];
		
		//insert
		for(int i = 0; i<rows; i++)
		{
			for(int j = 0 ;j<cols;j++)
			{
				System.out.println("Enter the element: ");
				arr[i][j] = sc.nextInt();
			}
			System.out.println();
		}
		for(int i = 0; i<rows;i++)
		{
			for(int j = 0; j<cols;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}
}