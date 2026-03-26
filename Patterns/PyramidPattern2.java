/*
Write a java program to print
			
		1 2 3 4 3 2 1
		  1 2 3 2 1
			1 2 1
			  1
*/

public class PyramidPattern2
{
	public static void main(String args[])
	{
		for(int i = 4; i>=1; i--)
		{
			//space
			for(int j = 4; j>i ;j--)
			{
				System.out.print(" ");
			}
			for(int j = 1; j<=i;j++)
			{
				System.out.print(j);
			}
			for(int j = i-1; j>=1;j--)
			{
				System.out.print(j);
			}
			System.out.println();
		}
	}
}
