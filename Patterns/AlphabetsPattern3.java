/* Write a java Program for
	A B C D
	A B C D
	A B C D
	A B C D
*/

class AlphabetsPattern3
{
	public static void main(String args[])
	{
		for(int i = 1; i<=4; i++)
		{
			char ch = 'A';
			for(int j = 1;j<=4;j++)
			{
				System.out.print(ch+" ");
				ch++;
			}
			System.out.println();
			
		}
	}
}