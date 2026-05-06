// Write a java program to refer current class method

class A
{
	public void m1()
	{
		System.out.println("M1-Method");
		this.m2();
	}
	public void m2()
	{
		System.out.println("M2-method");
	}
}
class ThisEx2
{
	public static void main(String args[])
	{
		A a = new A();
		a.m1();
	}
}