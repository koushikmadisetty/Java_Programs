// Write a java program display square of a matrix 

public class ArraySquareMatrix2
{
	public static void main(String args[])
	{
		int darr[][] = {{1,2,3},{4,5,6},{7,8,9}};
		
		for(int []arr : darr)
		{
			for(int i : arr)
			{
				System.out.print(i*i+" ");
			}
			System.out.println();
		}
	}
}