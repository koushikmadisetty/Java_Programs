// Write a java program to right rotation of given string

class RightRotationEx
{
	public static void main(String args[])
	{
		String s = "Ihubtalent";
		int cnt = 2;
		String s1 = s.substring(cnt);
		String s2 = s.substring(0,2);
		System.out.println(s1+s2);
	}
}