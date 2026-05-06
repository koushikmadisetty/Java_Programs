// Write a java program to refer super class methods

class A
{
	public void m1()
	{
		System.out.println("m1-Method");
	}
}
class B extends A
{
	public void m2()
	{
		super.m1();
		System.out.println("m2-Method");
	}
}
class SuperEx2
{
	public static void main(String args[])
	{
		B b = new B();
		b.m2();
	}
}