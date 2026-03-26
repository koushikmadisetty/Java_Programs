/*
Write a java program to print
 
	6 5 4 3 2 1
	 6 5 4 3 2
	  6 5 4 3
	   6 5 4
	    6 5
		 6
		 
*/

public class InvertedPyramid
{
	public static void main(String args[])
	{
		for(int i = 1; i<=6;i++)
		{
			for(int j =1; j<i;j++)
			{
				System.out.print(" ");
			}
			for(int j =6; j>=i;j--)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
}