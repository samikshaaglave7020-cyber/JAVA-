class Student 
{  
    String name;
    int age;
    Student(String n, int a)
    {
         name=n;
         age=a;
    }
void show()
{
 System.out.println("Name of student:"+name);
 System.out.println("Age is:"+age);
}
public static void main(String args[])
{
    Student s1=new Student("Samiksha",19);
    s1.show();
   
}
}