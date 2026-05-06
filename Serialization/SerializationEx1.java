// Write a java program on Serialization

import java.io.*;
class Person implements Serializable
{
	private String name;
	private int age;
	
	public Person (String name , int age)
	{
		this.name = name;
		this.age = age;
	}
	@Override
	public String toString()
	{
		return name+ " " +age;
	}
}
class SerializationEx1
{
	public static void main(String args[])
	{
		Person p = new Person("Koushik",22);
		try (ObjectOutputStream ostream = new ObjectOutputStream
			(new FileOutputStream("abc.ser"));)
		{
			ostream.writeObject(p);
			System.out.println("Serialization Done");
		}
		catch (IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
}