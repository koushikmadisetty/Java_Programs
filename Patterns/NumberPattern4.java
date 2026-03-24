/* 
write a java Program to print
	4 4 4 4 4 4 4
	4 3 3 3 3 3 4
	4 3 2 2 2 3 4
	4 3 2 1 2 3 4
	4 3 2 2 2 3 4
	4 3 3 3 3 3 4
	4 4 4 4 4 4 4
*/

class NumberPattern4
{
	public static void main(String args[])
	{
		int size = 7, n=4;
		for(int i =0; i<size;i++)
		{
			for(int j = 0; j<size;j++)
			{
				int result= n-Math.min(Math.min(i,j),Math.min(size-i-1,size-j-1));
				System.out.print(result+" ");
			}
			System.out.println();
		}
	}
}