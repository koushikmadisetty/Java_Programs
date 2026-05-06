//Write a java program to find missing elements in the array

import java.util.Arrays;
public class ArrayMissingEle
{
	public static void main(String args[])
	{
		int arr[] = {1,4,2,9};
		
		Arrays.sort(arr);//1,2,4,9
		
		for(int i = 0; i<arr.length-1;i++)
		{
			int start = arr[i];
			int end = arr[i+1];
			
			for(int j = start + 1; j<end; j++)
			{
				System.out.print(j+" ");
			}
		}
	}
}