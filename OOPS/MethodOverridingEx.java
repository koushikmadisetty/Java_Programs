// Write a java program for method overriding 

class Parent
{
	//overridden methods
	public void property()
	{
		System.out.println("House+Gold+Land");
	}
	public void marry()
	{
		System.out.println("Trisha");
	}
}
class Child extends Parent
{
	//overriding methods
	@Override
	public void marry()
	{
		System.out.println("Rashmika");
	}
}
class MethodOverridingEx
{
	public static void main(String args[])
	{
		Parent p = new Parent();
		p.property();
		p.marry();
		
		
		Child c = new Child();
		c.property();
		c.marry();
		
		Parent p1 = new Child();
		p1.property();
		p1.marry();
	}
}