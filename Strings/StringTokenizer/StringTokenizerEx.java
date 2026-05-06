// Write a java program on String Tokenizer

import java.util.StringTokenizer;
class StringTokenizerEx
{
	public static void main(String args[])
	{
		StringTokenizer st = new StringTokenizer("this is java class"," ");
		System.out.println(st.countTokens());
	}
}