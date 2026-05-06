// Write a java program for most repeating character in a string

class RepeatingCharacter
{
	public static void main(String args[])
	{
		String str = "ihubtalentinstitute";
		char alphabet = 0;
		int maxCount = 0;
		
		for(int i = 0; i<str.length();i++)
		{
			int count = 0;
			for(int j = 0; j<str.length();j++)
			{
				if(str.charAt(i) == str.charAt(j))
				{
					count++;
				}
			}
			if(count > maxCount)
			{
				maxCount = count;
				alphabet = str.charAt(i);
			}	
		}
		System.out.println(alphabet+" repeating for "+maxCount+" times ");
	}
}