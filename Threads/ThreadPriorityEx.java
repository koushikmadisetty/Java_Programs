//Write a java program to see the thread priority

class MyThread extends Thread
{
}
class ThreadPriorityEx
{
	public static void main(String args[])
	{
		System.out.println(Thread.currentThread().getPriority()); // main
		MyThread t = new MyThread();
		System.out.println(t.getPriority());//Thread - 0
		
		Thread.currentThread().setPriority(9);
		System.out.println(Thread.currentThread().getPriority()); // Parent Thread
		
		t.setPriority(4);
		System.out.println(t.getPriority());
	}
}