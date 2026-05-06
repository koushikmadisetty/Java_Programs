// write java program for the abstraction

abstract class Shape
{
	public abstract void draw();
}
class Circle extends Shape
{
	@Override
	public void draw()
	{
		System.out.println("Circle");
	}
}
class Rectangle extends Shape
{
	@Override
	public void draw()
	{
		System.out.println("Rectangle");
	}
}
class AbstractionExample
{
	public static void main(String args[])
	{
		Circle c = new Circle();
		c.draw();
		
		Rectangle r = new Rectangle();
		r.draw();
	}
}