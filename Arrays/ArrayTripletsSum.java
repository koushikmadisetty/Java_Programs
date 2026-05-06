//Write a java program to find the triplets of the elements equals to sum 
// sum = 10;

public class ArrayTripletsSum
{
	public static void main(String args[])
	{
		int[] arr = {5,7,2,3,1,9,6};
		
		for(int i = 0; i<arr.length; i++)
		{
			for(int j = i+1; j<arr.length; j++)
			{
				for(int k = j+1; k<arr.length; k++)
				{
					if(arr[i]+arr[j]+arr[k] == 10)
					{
						System.out.println(arr[i]+" "+arr[j]+" "+arr[k]);
					}
				}
			}
		}
	}
}

