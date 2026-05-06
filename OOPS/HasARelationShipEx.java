// Write a java program on a Has - A Relationship 

class QualityThought
{
	public String courseName()
	{
		return "Data Center Engineer";
	}
	public double courseFee()
	{
		return 20000d;
	}
	public String trainerName()
	{
		return "XYZ Trainer";
	}
}
class Mentor
{
	public void getCourseDetails()
	{
		QualityThought qt = new QualityThought();
		System.out.println("Course Name: "+qt.courseName());
		System.out.println("Course Fee: "+qt.courseFee());
		System.out.println("Trainer Name: "+qt.trainerName());
	}
}
class HasARelationShipEx
{
	public static void main(String args[])
	{
		Mentor m = new Mentor();
		m.getCourseDetails();
	}
}