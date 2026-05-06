/*
	Write a java program to encode the string
	input  : AAJF
	output : 1106
*/

public class DecodeString
{
	public static void main(String args[])
	{
		String str = "AAJF";
		
		for(int i = 0; i<str.length();i++)
		{
			char ch = str.charAt(i);
			int n = ch - 'A' + 1;
			
			if(Integer.toString(n).contains("0"))
			{
				System.out.print(n%10);
			}
			else
			{
				System.out.print(n);
			}
		}
	}
}
