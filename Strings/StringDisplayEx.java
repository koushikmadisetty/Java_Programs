/* Write a java program to display the string in given format
	
	input : this is java class
	output: this,is,java,class
*/
class StringDisplayEx
{
	public static void main(String args[])
	{
		String s = "this is java class";
		String s1 = s.join(",",s.split(" "));
		System.out.println(s1);
	}
}
	