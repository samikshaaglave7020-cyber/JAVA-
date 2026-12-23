//program for copy Constructor and also thjs

class Student
 {
String name;
int age;
Student(String n,int a)
{
    this.name=n;
this.age=a;
}
Student(Student s)
{
	this.name=s.name;
	this.age=s.age;
}
void display()
{
System.out.println("Name of student:"+name);
System.out.println("Age of student is:"+age);
}
public static void main(String args[])
{
Student s1=new Student("Samiksha", 19);

Student s2=new Student(s1);

s1.display();
s2.display();
	
			}
}