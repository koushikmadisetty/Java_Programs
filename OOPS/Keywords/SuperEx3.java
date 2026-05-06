// Write a java program to refer the super class constructor

class A
{
	A()
	{
		System.out.println("A - constructor");
	}
}
class B extends A
{
	B()
	{
		super();
		System.out.println("B - constructor"); 
	}
}
class SuperEx3
{
	public static void main(String args[])
	{
		B b = new B();
	}
}