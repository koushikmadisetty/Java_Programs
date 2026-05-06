// Write a java program for method overriding

class Parent
{
	public static void property()
	{
		System.out.println("House - not for sale");
	}
}
class Child extends Parent
{
	//@Override
	public static void property()
	{
		System.out.println("house for Sale");
	}
}
class MethodHidingEx
{
	public static void main(String args[])
	{
		Parent p = new Child();
		p.property();
	}
}