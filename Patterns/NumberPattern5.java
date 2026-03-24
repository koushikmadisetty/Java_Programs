/*
Write a java program to print
	1 
	2 3
	4 5 6
	7 8 9 0
*/

class NumberPattern5
{
	public static void main(String args[])
	{
		int k =1;
		for(int i = 1; i<=4;i++)
		{
			for(int j = 1; j<=i;j++)
			{
				if(k==10)
					System.out.print("0 ");
				else
					System.out.print(k+" ");
				k++;
			}
			System.out.println();
		}
	}
}