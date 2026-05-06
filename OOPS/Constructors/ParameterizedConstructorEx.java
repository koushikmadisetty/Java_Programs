// Write a java program for parameterized constructor

class Employee
{
	//current class variables
	int empId;
	String empName;
	double empSal;
	
	//parameterized constructor
	public Employee(int empId,String empName,double empSal)
	{
		this.empId = empId;
		this.empName = empName;
		this.empSal = empSal;
	}
	//getter methods
	public void getEmployeeDetails()
	{
		System.out.println("Employee Id: "+empId);
		System.out.println("Employee Name: "+empName);
		System.out.println("Employee Salary: "+empSal);
	}
}
class ParameterizedConstructorEx
{
	public static void main(String args[])
	{
		Employee e = new Employee(101,"Koushik",100000d);
		e.getEmployeeDetails();
	}
}