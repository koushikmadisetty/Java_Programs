/* Write a java Program for
	A A A A
	B B B B
	C C C C
	D D D D
*/

class AlphabetsPattern
{
	public static void main(String args[])
	{
		char ch = 'A';
		for(int i = 1; i<=4; i++)
		{
			for(int j = 1;j<=4;j++)
			{
				System.out.print(ch+" ");
			}
			System.out.println();
			ch++;
		}
	}
}