// write a java program to achieve multiple inheritence using interface

interface Training 
{
	void courseName();
}
interface Practicals
{
	void mockTest();
}
class Job implements Training,Practicals
{
	@Override
	public void courseName()
	{
		System.out.println("Full stack java");
	}
	@Override
	public void mockTest()
	{
		System.out.println("System Mock Test");
	}
}
class MultipleInheritenceEx
{
	public static void main(String args[])
	{
		Job j = new Job();
		j.courseName();
		j.mockTest();
	}
}