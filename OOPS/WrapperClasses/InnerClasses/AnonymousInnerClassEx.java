// Write a java program for anonymous inner class

interface Animal
{
	public abstract void sound();
}
class AnonymousInnerClassEx
{
	public static void main(String args[])
	{
		Animal a = new Animal()
		{
			public void sound()
			{
				System.out.println("Bow Bow");
			}
		};
		a.sound();
	}
}