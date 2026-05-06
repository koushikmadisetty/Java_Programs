// Write a java program for the Normal Inner class

class NormalInnerClassEx
{
	class Inner
	{
		public void m1()
		{
			System.out.println("Inner Class");
		}
	}
	public static void main(String args[])
	{
		NormalInnerClassEx.Inner i = new NormalInnerClassEx().new Inner();
		i.m1();
		
		//new NormalInnerClassEx.new Inner().m1();
	}
}