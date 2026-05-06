// Write a java program to add the element at specific index
// ele = 10, index = 2

import java.util.Arrays;
public class ArrayEleAdd
{
	public static void main(String args[])
	{
		int[] arr = {7,9,6,1,2,8};
		int ele = 10;
		int index = 2;
		
		arr = Arrays.copyOf(arr,arr.length+1);
		
		for(int i = arr.length-1; i>= index;i--)
		{
			arr[i] = arr[i-1];	
		}
		arr[index] = ele;
		
		System.out.print(Arrays.toString(arr));
	}
}