// Write a java program to find transpose of matrix

public class TransposeofMatrix
{
	public static void main(String args[])
	{
		int arr1[][] = {{1,2,3},{4,5,6},{7,8,9}};
		int rows = arr1.length;
		int cols = arr1[0].length;
		int arr2[][] = new int[rows][cols];
		
		for(int i = 0; i<rows; i++)
		{
			for(int j = 0; j<cols;j++)
			{
				arr2[j][i] = arr1[i][j];
			}
		}
		for(int arr[] : arr2)
		{
			for(int i : arr)
			{
				System.out.print(i+" ");
			}
			System.out.println();	
		}
	}
}