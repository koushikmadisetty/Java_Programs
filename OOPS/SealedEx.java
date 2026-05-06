// Write a java program on sealed classes

sealed class A permits B
{
	public void m1()
	{
		System.out.println("m1-Method");
	}
}
final class B extends A
{
	public void m2()
	{
		System.out.println("M2-Method");
	}
}
class SealedEx
{
	public static void main(String args[])
	{
		A a = new A();
		a.m1();
		
		B b = new B();
		b.m1();
		b.m2();
	}
}