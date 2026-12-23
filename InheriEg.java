import java.lang.*;
class Parrent
    {
        String name="Samiksha";
        String address="padali";
    void show ()    
    {System.out.println("name is:"+name);
    }
    }
class Child extends Parrent
{
 int PRN=234;
void display()
{
    System.out.println("PRN number is:"+PRN);
}
public static void main (String args[])
{
   Child c1= new Child();
   c1.show();
   c1.display();
}
    }
