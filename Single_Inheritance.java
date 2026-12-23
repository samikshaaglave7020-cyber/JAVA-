class Employee
{
    String name="Samiksha";
    int salary=40000;
}
class Executive extends Employee
{
    int bonus=2000;
    int total=salary+bonus;
    void Display()
    {
    System.out.println("Name of employee:"+name);
    System.out.println("Total salary with bonus got by samiksha:"+total);
}

public static void main(String args[])
{
    Executive e1=new Executive();
    e1.Display();
   }
}
