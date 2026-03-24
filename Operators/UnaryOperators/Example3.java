class Example3
{
	public static void main(String args[])
	{
		int i = 10;
		int j = 100;
		100++;//j++ then it becomes 101
		int k = 10;
		System.out.println(i++ + ++i);//22
		System.out.println(j);//C.T.E variable can be incremented but not value 
		System.out.println((++k)++);//C.T.E
	}
}