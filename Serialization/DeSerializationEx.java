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
class DeSerializationEx
{
	public static void main(String args[])
	{
		try (ObjectInputStream istream = new ObjectInputStream
			(new FileInputStream("abc.ser"));)
		{
			Person p = (Person)istream.readObject();
			System.out.println(p);
		}
		catch (IOException | ClassNotFoundException e)
		{
			e.printStackTrace();
		}
	}
}