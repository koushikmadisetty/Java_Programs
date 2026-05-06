// Write a java program to insert a word at particular index

class InsertWord
{
	public static void main(String args[])
	{
		String str = "JavaStudents";
		String word = "For";
		int index = 4;
		
		String s1 = str.substring(0,index);
		String s2 = str.substring(index);
		
		str = s1+word+s2;
		System.out.println(str);
	}
}