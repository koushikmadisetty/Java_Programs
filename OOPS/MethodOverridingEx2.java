// Write a java program for method overriding

class Parent
{
	public final void property()
	{
		System.out.println("House - not for sale");
	}
}
class Child extends Parent
{
	@Override
	public void property()
	{
		System.out.println("house for Sale");
	}
}
class MethodOverridingEx2
{
	public static void main(String args[])
	{
		Parent p = new Child();
		p.property();
	}
}