// Write a java program to find unique ele

public class ArrayUniqueEle
{
	public static void main(String args[])
	{
		int[] arr = {5,2,1,3,6,1,7,5,9};
		
		for(int i =0; i<arr.length;i++)
		{
			int count = 0;
			for(int j = 0; j<arr.length;j++)
			{
				if(arr[i] == arr[j])
				{
					count++;
				}
			}
			if(count ==1)
				System.out.println(arr[i]+" ");
		}
	}
}