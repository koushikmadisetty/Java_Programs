//write a java program on Singleton class

class Singleton
{
	static Singleton single = null;
	private Singleton()
	{
		System.out.println("Constructor");
	}
	public static Singleton getInstance()
	{
		if(single == null)
		{
			single = new Singleton();
		}
		return single;
	}
}
class SingleTonClassEx
{
	public static void main(String args[])
	{
		Singleton s1 = Singleton.getInstance();
		System.out.println(s1.hashCode());
		
		Singleton s2 = Singleton.getInstance();
		System.out.println(s2.hashCode());
	}
}