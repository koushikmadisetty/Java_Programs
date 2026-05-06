// Write a java program to refer super class variable

class A
{
	int i = 1,j = 2;
}
class B extends A
{
	int i = 10; int j = 20;
	
	B(int i, int j)
	{
		System.out.println(this.i+" "+this.j);
		System.out.println(i+" "+j);
		System.out.println(super.i+" "+super.j);
	}
}
class SuperEx1
{
	public static void main(String args[])
	{
		B b = new B(100,200);
	}
}