// Write a java program to delete the particular part of string

class DeleteStringEx
{
	public static void main(String args[])
	{
		String s = " This is java class ";
		String delete = "is";
		s = s.replace(delete,"");
		System.out.println(s);
	}
}