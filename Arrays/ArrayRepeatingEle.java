//Write a java program to find out most repeating element

public class ArrayRepeatingEle
{
	public static void main(String args[])
	{
		int arr[] = {2,1,5,2,6,2,9,9,2,4,2,1,1,2,9};
		int element = 0;
		int maxCount = 0;
		for(int i = 0; i<arr.length;i++)
		{
			int count = 0;
			for(int j = 0; j<arr.length;j++)
			{
				if(arr[i] == arr[j])
				{
					count++;
				}
			}
			if(count > maxCount)
			{
				maxCount = count;
				element = arr[i];
			}
		}
		System.out.println(element +" repeating " +maxCount +" Times" );
	}
}