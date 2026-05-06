// Write a java program to remove special character from string

class RemoveSplCharEx
{
	public static void main(String args[])
	{
		String s = "I%h@ub*Ta$le#nt";
		s = s.replaceAll("[^A-Za-z0-9]","");
		System.out.println(s);
	}
}