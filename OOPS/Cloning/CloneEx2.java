// Write a java program for cloning

class CloneEx2
{
	int i = 10;
	
	public static void main(String args[])
	{
		CloneEx c = new CloneEx();
		System.out.println(c.i); // 10
		System.out.println(c.hashCode());
		
		CloneEx c2 = c;
		System.out.println(c2.i);
		System.out.println(c2.hashCode());
	}
}