class Employee
 {
     String name="Ramkrushna";
     
     Employee()
     {
         System.out.println("Parrent constructor");
     }
     
     void work()
     {
         System.out.println("Parrent class method is called");
     }
 }
 class Child extends Employee
 {
    String name="suraj";
    void show()
    {
    System.out.println("Child class:"+name);
     System.out.println("Parrent class:"+super.name);
    }
    
    void  work()
    {
        super.work();
        System.out.println("Child class method execited...");
    }
    
 Child()
 {
    super();
   System.out.println("Child class constructor");     
    }    
    public static void main (String args[])
    {
     Child s=new Child();
     s.show();   
     s.work();
   
    }
 }
  