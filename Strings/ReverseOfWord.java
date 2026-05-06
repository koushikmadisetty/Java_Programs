/*
	Write a java program to display reverse of a word in a given string
	
	input  : This is java class
	output : sihT si avaj ssalc
*/

class ReverseOfWord
{
	public static void main(String args[])
	{
		String str = "This is java class";
		String[] sarr = str.split(" ");
		
		for(String s : sarr)
		{
			String rev = "";
			for(int i = s.length()-1; i>=0; i--)
			{
				rev += s.charAt(i);
			}
			System.out.print(rev+" ");
		}
	}
}