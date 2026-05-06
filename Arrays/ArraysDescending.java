//Write a Java program to display array elements in descending order without using sort method?

public class ArraysDescending
{
	public static void main(String args[])
	{
		int arr[] = {1,5,3,7,9,4};
		
		int temp;
		for(int i = 0;i<arr.length-1;i++)
		{
			if(arr[i] < arr[i+1])
			{
				temp = arr[i];
				arr[i] = arr[i+1];
				arr[i+1] = temp;
				i=-1;
			}
		}
		for(int i : arr)
		{
			System.out.print(i+" ");
		}
	}
}