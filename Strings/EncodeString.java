/*
	Write a java program to encode the string
	input  : 1106
	output : AAJF 
*/

class EncodeString
{
	public static void main(String args[])
	{
		String str = "1106";
		for(int i = 0; i<str.length();i++)
		{
			int n = Character.getNumericValue(str.charAt(i));
			
			if(n>0)
			{
				System.out.print((char)('A'+n-1));
			}
			else
			{
				int k = Integer.parseInt(str.substring(i-1,i+1));
				System.out.print((char)('A'+k-1));
			}
		}
	}
}