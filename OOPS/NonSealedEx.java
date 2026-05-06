// Write a java program on nonsealed classes

sealed class A permits B
{
	public void m1()
	{
		System.out.println("m1-Method");
	}
}
non-sealed class B extends A
{
	public void m2()
	{
		System.out.println("M2-Method");
	}
}
final class C extends B
{
	public void m3()
	{
		System.out.println("M3-Method");
	}
}
class NonSealedEx
{
	public static void main(String args[])
	{
		A a = new A();
		a.m1();
		
		B b = new B();
		b.m1();
		b.m2();
		
		C c = new C();
		c.m1();
		c.m2();
		c.m3();
	}
}