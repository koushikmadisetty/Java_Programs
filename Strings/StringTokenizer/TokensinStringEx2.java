// Write a java program to print tokens in String

import java.util.StringTokenizer;
class TokensinStringEx2
{
	public static void main(String args[])
	{
		StringTokenizer st = new StringTokenizer("this is java class"," ");
		while(st.hasMoreTokens())
		{
			String s = st.nextToken();
			System.out.println(s);
		}
	}
}