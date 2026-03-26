/* Write a java program to print
		
		1			  1
		1 2			2 1
		1 2 3	  3 2 1
		1 2 3 4 4 3 2 1
*/

public class CombinePattern1
{
	public static void main(String args[])
	{
		for(int i = 1; i<=4; i++)
		{
			for(int j = 1; j<=i;j++)
			{
				System.out.print(j);
			}
			//space
			for(int j = 4;j>i;j--)
			{
				System.out.print("  ");
			}
			for(int j = i; j>=1;j--)
			{
				System.out.print(j);
			}
			System.out.println();
		}
	}
}