/*
	Jack purchased a new laptop for his office work. His son stated learning how to 
	frame the words using alphabets. Jack wants to write a profram to find the longest
	word created by his son.
*/

class TrickyProblem
{
	public static void main(String args[])
	{
		String str = "Apple cat banana elephant dark";
		String[] sarr = str.split(" ");
		
		int length = Integer.MIN_VALUE;
		String word = "";
		
		for(String s : sarr)
		{
			if(s.length() > length)
			{
				length = s.length();
				word = s;
			}
		}
		System.out.println(word);
	}
}