// Write a java program to display the string uppercase words

class StringUpperCase
{
	public static void main(String args[])
	{
		String str = "This is Java class for Student";
		
		String[] sarr = str.split(" ");
		
		for(String s : sarr)
		{
			if(Character.isUpperCase(s.charAt(0)))
			{
				System.out.print(s+" ");		
			}
		}
	}
}