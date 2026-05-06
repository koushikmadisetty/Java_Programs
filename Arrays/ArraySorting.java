// Write a Java program to display array elements in sorting order?

import java.util.Arrays;
public class ArraySorting
{
	public static void main(String args[])
	{
		int arr[] = {6,4,7,5,2,8};
		
		Arrays.sort(arr);
		for(int i : arr)
		{
			System.out.print(i+" ");
		}
	}
}