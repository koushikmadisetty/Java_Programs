// Write a java program for Instance Block
class InstanceBlock2 
{
	int a;
	{
		a = 100;
	}
	public static void main(String[] args) 
	{
		InstanceBlock2 i = new InstanceBlock2();
		System.out.println(i.a);
	}
}
