// Write a java program for constructor overloading

class A
{
	A()
	{
		System.out.println("0-arg Constructor");
	}
	A(int i)
	{
		System.out.println("int-arg Constructor");
		System.out.println(i);
	}
	A(double d)
	{
		System.out.println("double arg Constructor");
		System.out.println(d);
	}
}
class ConstructorOverLoadingEx
{
	public static void main(String args[])
	{
		A a1 = new A();
		A a2 = new A(10);
		A a3 = new A(10000d);
	}
}