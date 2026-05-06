// Write a java program to find least element in the array

public class ArrayLeast
{
	public static void main(String args[])
	{
		int[] arr = {7,6,5,8,4,3};
		int small = arr[0];
		
		for(int i : arr)
		{
			if(i<small)
			{
				small = i;
			}
		}
		System.out.println(small);
	}
}