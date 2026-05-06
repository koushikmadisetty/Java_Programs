// Write a java program to display vowels in the string

class StringVowelsEx
{
	public static void main(String args[])
	{
		String s = "umbrella";
		for(int i = 0; i<s.length();i++)
		{
			char ch = s.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
			{
				System.out.println(ch+" ");	
			}
		}
	}
}