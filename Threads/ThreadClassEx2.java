// Write a java program to extend the thread class

class MyThread extends Thread
{
	//Work of a thread
	public void run()
	{
		for(int i = 1; i<=5;i++)
		{
			System.out.println("Child-Thread");
		}
	}
}
class ThreadClassEx2
{
	public static void main(String args[])
	{
		//instantiate a thread
		MyThread t = new MyThread();
		
		//no new thread
		t.run();
		
		for(int i = 1; i<=5;i++)
		{
			System.out.println("Parent-Thread");
		}
	}
}