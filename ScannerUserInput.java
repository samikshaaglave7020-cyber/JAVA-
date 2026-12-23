import java.util.*;
class ScannerUserInput
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enetr name:");
        String name=sc.nextLine();
        
       System.out.print("Enetr age:");
        int age=sc.nextInt();
       System.out.print("Enetr salary:");
        float salary=sc.nextFloat();
        
System.out.println("Name:"+name);
System.out.println("Age:"+age);
System.out.println("Salary:"+salary);

    }
}