// Write a java progrma for single level Inheritence

class A
{
	public void m1()
	{
		System.out.println("M1-Method");
	}
}
class B extends A
{
	public void m2()
	{
		System.out.println("M2-Method");
	}
}
class SingleLevelInheritenceEx
{
	public static void main(String args[])
	{
		A a = new A();
		a.m1();
		
		B b = new B();
		b.m1();
		b.m2();
		
		System.out.println("Main Method");
	}
}