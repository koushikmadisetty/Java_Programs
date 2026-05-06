class Engine
{
	public void engineStart()
	{
		System.out.println("Engine Started");
	}
}
class Car
{
	Engine e;
	Car()
	{
		e = new Engine();
	}
	public void carStart()
	{
		e.engineStart();
		System.out.println("Car Started");
	}
}
class CompositionEx
{
	public static void main(String args[])
	{
		Car c = new Car();
		c.carStart();
	}
}