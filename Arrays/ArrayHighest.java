//Write a java program to find out the highest elemnet from array

public class ArrayHighest
{
	public static void main(String args[])
	{
		int[] arr = {7,4,9,5,2,6,8};
		
		int big = arr[0];
		for(int i:arr)
		{
			if(i>big)
			{
				big = i;
			}
		}
		System.out.println(big);
	}
}