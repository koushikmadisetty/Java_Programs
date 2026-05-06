// Write a java program multiple interface extends

interface A
{
	void m1();
}
interface B
{
	void m2();
}
interface C extends A,B
{
	void m3();
}
class D implements C
{
	@Override
	public void m1()
	{
		System.out.println("M1-Method");
	}
	@Override
	public void m2()
	{
		System.out.println("M2-method");
	}
	@Override
	public void m3()
	{
		System.out.println("M3-method");
	}
}
class InterfaceEx3
{
	public static void main(String args[])
	{
		C c = new D();
		c.m1();
		c.m2();
		c.m3();
	}
}