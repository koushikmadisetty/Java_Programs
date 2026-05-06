// Write a java program for static inner class

class StaticInnerClassEx
{
	static class Inner
	{
		public void m1()
		{
			System.out.println("inner class");
		}
	}
	public static void main(String args[])
	{
		Inner i = new Inner();
		i.m1();
	}
}