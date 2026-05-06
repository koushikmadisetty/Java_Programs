//Write a java program for the setting the thread Name

class MyThread extends Thread
{
}
class ThreadNameEx
{
	public static void main(String args[])
	{
		System.out.println(Thread.currentThread().getName()); // main
		MyThread t = new MyThread();
		System.out.println(t.getName());//Thread - 0
		
		Thread.currentThread().setName("Parent-Thread");
		System.out.println(Thread.currentThread().getName()); // Parent Thread
		
		t.setName("Child-Thread");
		System.out.println(t.getName());
	}
}