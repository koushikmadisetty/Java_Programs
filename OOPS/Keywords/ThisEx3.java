class A
{
	A()
	{
		System.out.println("Zero - Arg Constructor");
	}
	A(int i)
	{
		this();
		System.out.println("int arg Constructor");
	}
	A(double d)
	{
		this(10);
		System.out.println("Double arg Constructor");
	}
}
class ThisEx3
{
	public static void main(String args[])
	{
		A a = new A(153.5d);
	}
}