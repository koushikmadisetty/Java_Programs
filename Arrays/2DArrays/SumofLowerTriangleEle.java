// Write a java program to find the sum of Lower triangle matrix

public class SumofLowerTriangleEle
{
	public static void main(String args[])
	{
		int arr[][] = {{1,2,3},{4,5,6},{7,8,9}};
		
		int rows = arr.length;
		int cols = arr[0].length;
		
		int sum = 0;
		for(int i = 0; i<rows; i++)
		{
			for(int j = 0; j<cols; j++)
			{
				if(i>j)
					sum += arr[i][j];
			}
		}
		System.out.println("Sum of Lower Triangle Elements: "+sum);
	}
}