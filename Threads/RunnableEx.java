//Write a java program for implementing the Runnable Interface

class MyRunnable implements Runnable
{
	public void run()
	{
		for(int i = 1; i<=5; i++)
		{
			System.out.println("Child-Thread");
		}
	}
}
class RunnableEx
{
	public static void main(String args[])
	{
		MyRunnable r = new MyRunnable();
		Thread t = new Thread(r); //r is a targetable interface
		t.start();
		
		for(int i = 1; i<=5; i++)
		{
			System.out.println("Parent-thread");
		}
	}
}