class Student {
void student_method()
{
	System.out.println(" It is a student method..");}
	}
class Science extends Student
{
	void science_Method()
	{
		System.out.println("I am a science student..");
	}
}
class Commerce extends Student
{
		void commerce_Method()
		{
		    System.out.println("I am a commerce student..");
		}
}

class Arts extends Student
{
		void arts_Method()
		{
		    System.out.println("I am a arts student");}
}
class Main
{	
	public static void main(String[] args) {
	
		Science s=new Science();
		Commerce c=new Commerce();
		Arts a=new Arts();
		Student d=new Student();
			
		s.student_method();
		c.student_method();
		a.student_method();
		s.science_Method();
		c.commerce_Method();
		a.arts_Method();	
	}
}