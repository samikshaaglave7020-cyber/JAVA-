import java.lang.*;
class ConstructorDemo
{
    ConstructorDemo()
 {
        System.out.println("default constructor is called..");
}
    ConstructorDemo(int x,int y)
{
        int div=x/y;
        System.out.println("Result of 2 parameter constructor(division):"+div);
}
    ConstructorDemo(int l, int b,int h)
{
        int vol=l*b*h;
        System.out.println("Result of 3 parameter constructor is(volume):"+vol);
  }
public static void main(String args[])
{
 ConstructorDemo C=new ConstructorDemo();
 ConstructorDemo C2=new ConstructorDemo(2,4);
 ConstructorDemo C3=new ConstructorDemo(2,3,4);
}
}