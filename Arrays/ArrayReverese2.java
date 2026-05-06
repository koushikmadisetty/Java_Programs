// Write a java program to reverse the array without using another array

public class ArrayReverese2
{
	public static void main(String args[])
	{
		int arr[] = {6,9,1,4,2,7};
		int start = 0, end = arr.length-1;
		
		while (start<end)
		{
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			
			start ++;
			end --;
		}
		for(int i : arr)
		{
			System.out.print(i+" ");
		}
	}
}