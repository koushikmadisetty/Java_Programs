/*
	Write a java program to display permutation of String
	input : ABC
	output : ABC ACB BAC BCA CBA CAB
*/

public class PermutationOfString
{
	public static void main(String args[])
	{
		String str = "ABC";
		
		for(int i = 0; i<str.length();i++)
		{
			for(int j = 0; j<str.length();j++)
			{
				for(int k = 0; k<str.length();k++)
				{
					if(i == j || i == k || j == i|| j==k || k == i || k == j)
					{
						continue;
					}
					else
						System.out.println(str.charAt(i)+""+str.charAt(j)+""+str.charAt(k));
				}
			}
		}
	}
}