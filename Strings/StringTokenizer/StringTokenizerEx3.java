// Write a java program on String tokenizer

import java.util.StringTokenizer;
class StringTokenizerEx3
{
	public static void main(String args[])
	{
		StringTokenizer st = new StringTokenizer("9,99,999",",");
		while(st.hasMoreTokens())
		{
			String s = st.nextToken();
			System.out.println(s);
		}
	}
}