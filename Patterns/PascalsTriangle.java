/*
	Write a java program to print pascals Triangle
			1
		   1 1 
		  1 2 1
		 1 3 3 1
		1 4 6 4 1
*/

public class PascalsTriangle
{
	public static void main(String args[])
	{
		for(int i= 0;i<5;i++)
		{
			for(int j = 4; j>i;j--)
			{
				System.out.print(" ");
			}
			int result = 1;
			for(int k = 0; k<=i;k++)
			{
				System.out.print(result+" ");
				result = result * (i-k)/(k+1);;
			}
			System.out.println();
		}
	}
}