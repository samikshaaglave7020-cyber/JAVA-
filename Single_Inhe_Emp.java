import java.lang.*;
import java.util.*;
class Employee
 {
     float salary;
     String name;
     int empNo;
     void Accept()
     {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("enter name:");
	name=sc.nextLine();
	
	System.out.println("enter employee id:");
	empNo=sc.nextInt();
	
	System.out.println("enter salary:");
	salary=sc.nextFloat();
     }
 void Display()
 {
     System.out.println("Name of employee:"+name);
     System.out.println("Employee number:"+empNo);
     System.out.println("Salary of employee:"+salary);
 }
 }
 class Programmer extends Employee
 {
   
    float HRA=200;
    int bonus=4000;;
    float total_Salary;
    
    void Calculate_Sal()
    {
        total_Salary=salary+HRA+bonus;
    System.out.println("Total salary of employee:"+total_Salary);
    }
	public static void main(String[] args) {
	
		Programmer p=new Programmer();
		
			p.Accept();
			p.Display();
			p.Calculate_Sal();	
	}
}