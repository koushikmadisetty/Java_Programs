// write a java program on Aggregation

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
		
	}
	public void carStart()
	{
		System.out.println("Car Started");
	}
}
class AggreagationEx
{
	public static void main(String args[])
	{
		Engine e = new Engine();
		e.engineStart();
		Car c = new Car();
		c.carStart();
	}
}