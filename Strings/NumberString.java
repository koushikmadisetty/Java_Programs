/* 
	Write a java program to display string in number format
	input  : H2ow Are3 Hello Y4ou
	output : Hello How Are You
*/

class NumberString
{
	public static void main(String args[])
	{
		String str = "H2ow Are3 Hell1o Y4ou";
		String[] words = str.split(" ");
		String[] result = new String[words.length];
		
		for(String word : words)// H2ow
		{
			String text = "";
			int position = 0;
			
			for(char ch : word.toCharArray())
			{
				if(Character.isDigit(ch))
				{
					position = ch - '0'; 
				}
				else
				{
					text += ch;
				}
			}
			result[position - 1] = text; 
		}
		for(String s : result)
		{
			System.out.print(s+ " ");
		}
	}
}