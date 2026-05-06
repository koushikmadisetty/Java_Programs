// Write a java program for print tokens in String

import java.util.StringTokenizer;
class TokensinString
{
	public static void main(String args[])
	{
		StringTokenizer st = new StringTokenizer("this is java class"," ");
		while(st.hasMoreElements())
		{
			String s = (String)st.nextElement();
			System.out.println(s);
		}
	}
}