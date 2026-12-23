import java.util.*;
public class W04_p4
{
    static class Employee
    {
        protected int salary;
    }
    
    static class Manager extends Employee
    {
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int s=sc.nextInt();
        
        Manager m=new Manager();
    m.salary=s;
     System.out.print("Salary is:"+m.salary);
    }
}