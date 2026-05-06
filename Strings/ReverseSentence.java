// Write a java program to to reverse a sentence

class ReverseSentence
{
	public static void main(String args[])
	{
		String str = "this is java class";
		String[] sarr = str.split(" ");
		
		String result = "";
		for(int i = sarr.length-1; i>=0; i--)
		{
			result += sarr[i];
			result += " ";
		}
		System.out.println(result);
	}
}