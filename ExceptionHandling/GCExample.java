// Write a java program on finalize

class GCExample
{
	int i = 10;
	public static void main(String args[])
	{
		GCExample t = new GCExample();
		System.out.println(t.i);
		
		System.gc();
	}
	public void finalize()
	{
		System.out.println("Finalize Method");
	}
}