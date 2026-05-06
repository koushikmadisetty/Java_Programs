// Write a java program to print the sprial form of a matrix ?

public class ArraySpiral
{
	public static void main(String args[])
	{
		int matrix[][] = {{1,2,3},{4,5,6},{7,8,9}};
		
		int top = 0;
		int bottom = matrix.length - 1;
		int left = 0;
		int right = matrix[0].length - 1;
		
		while(true)
		{
			// Left to Right
			if(left > right) break;
			for(int i = left; i <= right; i++)
			{
				System.out.print(matrix[top][i] + " ");
			}
			top++;

			// Top to Bottom
			if(top > bottom) break;
			for(int i = top; i <= bottom; i++)
			{
				System.out.print(matrix[i][right] + " ");
			}
			right--;

			// Right to Left
			if(left > right) break;
			for(int i = right; i >= left; i--)
			{
				System.out.print(matrix[bottom][i] + " ");
			}
			bottom--;

			// Bottom to Top
			if(top > bottom) break;
			for(int i = bottom; i >= top; i--)
			{
				System.out.print(matrix[i][left] + " ");
			}
			left++;
		}
	}
}