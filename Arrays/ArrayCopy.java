// Write a Java program to copy the array?

import java.util.Arrays;
public class ArrayCopy
{
	public static void main(String args[])
	{
		int[] arr1 = {10,20,30,40,50};
		
		int[] arr2 = new int[arr1.length];
		arr2 = arr1;
		
		for(int i : arr2)
		{
			System.out.println(i+" ");
		}
	}
}