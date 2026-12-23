public class Employee{
	String name;
	int age;
	int salary;
	
	Employee(String s, int a, int sal)
	{
	    name=s;
	    age=a;
	    salary=sal;
	}
	void display()
{
	    System.out.println(name+"\t"+age+"\t"+salary);
}
}
class main
{
	public static void main(String[] args) {

		Employee[ ] emp={
		new Employee("Sami", 19, 20388), new Employee("siraj", 20,29393),
		new Employee("Sumit",26,839999)
		};
	System.out.println("name\tage\tsalary");
		
				for(int i=0; i<3;i++)
				{
				    emp[i].display();
	     }				
	}
}