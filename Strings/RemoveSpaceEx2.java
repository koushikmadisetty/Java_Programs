// Write a java program to remove spaces from the string

class RemoveSpaceEx2
{
	public static void main(String args[])
	{
		String s = " I hu b tal en t ";
		//s = s.replace(" ","");
		//s = s.replaceAll("[^A-Za-z0-9]","");
		s = s.replaceAll("\\s","");
		System.out.println(s);
	}
}