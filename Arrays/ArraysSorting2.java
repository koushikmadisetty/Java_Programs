// Write a Java program to display array elements in sorting order without using sort method?

public class ArraysSorting2
{
	public static void main(String args[])
	{
		int arr[] = {4,6,3,9,2,1};
		
		int temp ;
		for(int i = 0; i<arr.length-1; i++)
		{
			if(arr[i]>arr[i+1])
			{
				temp = arr[i];
				arr[i] = arr[i+1];
				arr[i+1] = temp;
				i = -1;
			}
		}
		for(int i :arr)
		{
			System.out.print(i+" ");
		}
	}
}