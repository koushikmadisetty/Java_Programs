//Write a java program to find the duplicate and unique alphabets from a string

class DuplicateElements
{
	public static void main(String args[])
	{
		String str = "mississippie";
		String duplicates = "";
		String unique = "";
		
		for(int i = 0; i<str.length();i++)
		{
			String current = Character.toString(str.charAt(i));
			if(unique.contains(current))
			{
				if(!duplicates.contains(current))
				{
					duplicates += current;
					continue;
				}
				else
				{
					continue;
				}
			}
			unique += current;
		}
		System.out.println("Duplicate Alphabets: "+duplicates);
		System.out.println("Unique Alphabets : " +unique);
	}
}