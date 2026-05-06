/* 
	Write a java program to display pair of elements equals to given sum
	sum = 10;
*/

public class ArrayPairSum
{
	public static void main(String args[])
	{
		int[] arr = {5,7,2,3,1,9,6};
		
		for(int i = 0; i<arr.length;i++)
		{
			for(int j = i+1; j<arr.length;j++)
			{
				if(arr[i]+arr[j] == 10)
				{
					System.out.println(arr[i]+ " " + arr[j]);
				}
			}
		}
	}
}