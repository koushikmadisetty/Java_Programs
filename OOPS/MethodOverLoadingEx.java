// Write a java program for method overloading example

class MeeSeva
{
	public void search(int VoterId)
	{
		System.out.println("Details found via voter Id");;
	}
	public void search(String houseNo)
	{
		System.out.println("Details found via House No");
	}
	public void search(long aadharNo)
	{
		System.out.println("Details found via aadharNo");
	}
}
class MethodOverloadingEx
{
	public static void main(String args[])
	{
		MeeSeva ms = new MeeSeva();
		ms.search(123);
		ms.search("12D123-A2");
		ms.search(123456L);
	}
}