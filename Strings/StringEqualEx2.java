// Write a java program to find out both Strings are equal or not ?

class StringsEqualEx2
{
	public static void main(String args[])
	{
		String s1 = new String("ihub");
		String s2 = new String("IHUB");
		
		System.out.println((s1.equalsIgnoreCase(s2))? "Both are same ": "both are not same");
	}
}