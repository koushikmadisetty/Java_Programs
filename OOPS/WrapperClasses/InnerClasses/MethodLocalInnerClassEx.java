// Write a java program for method local inner class

class MethodLocalInnerClassEx
{
	public void m1()
	{
		class Inner
		{
			public void sum(int a,int b)
			{
				System.out.println(a+b);
			}
		}
		
		Inner i = new Inner();
		i.sum(1,2);
		i.sum(10,20);
		i.sum(100,200);
	}
	public static void main(String args[])
	{
		MethodLocalInnerClassEx o = new MethodLocalInnerClassEx();
		o.m1();
	}
}