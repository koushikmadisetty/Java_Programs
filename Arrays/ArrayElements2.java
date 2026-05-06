/*
Write a java program to display array elements which are greater to its immediate
predecessor and successor and consider first and last element having only one neighbour
*/

public class ArrayElements2
{
	public static void main(String args[])
	{
		int arr[] = {7,2,5,32,4,12,90};
		int n = arr.length;
		
		//first element
		if(arr[0] > arr[1])
		{
			System.out.print(arr[0]+" ");
		}
		//middle elements
		for(int i = 1; i< n-1; i++)
		{
			if(arr[i]>arr[i-1] && arr[i] >arr[i+1])
			{
				System.out.print(arr[i]+" ");
			}
		}
		//last element
		if(arr[n-1]>arr[n-2])
		{
			System.out.print(arr[n-1]+" ");
		}
	}
}