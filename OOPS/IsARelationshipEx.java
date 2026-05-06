// Write a java program for Is - A - Relationship

class Parent
{
	public void methodOne()
	{
		System.out.println("method-one");
	}
}
class Child extends Parent
{
	public void methodTwo()
	{
		System.out.println("method-Two");
	}
}
class IsARelationshipEx
{
	public static void main(String args[])
	{
		Parent p = new Parent();
		p.methodOne();
		
		Child c = new Child();
		c.methodOne();
		c.methodTwo();
		
		Parent p1 = new Child();
		p1.methodOne();
	}
}