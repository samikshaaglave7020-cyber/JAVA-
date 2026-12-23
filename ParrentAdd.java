import java.lang.*;
class Parrent
{
    int a=10;
    int b=20;
    int add, sub;
    void addition()
 {
     add=a+b;
     System.out.println("Addition="+add);
 }
}
class Child extends Parrent
{
    void display()
    {
     sub=a-b;
    System.out.println("Substraction is:"+sub);
}
public static void main(String args[])
{
    Child c1= new Child();
    c1.addition();
    c1.display();
}
}