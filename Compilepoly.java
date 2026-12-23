import java.lang.*;
 class StaticBinding
  {
void display(String s)
{System.out.println("String method:"+s);
}
void display(int num)
{
    System.out.println("Integer method:"+num);
}
public static void main(String args[])
{
    StaticBinding S1=new StaticBinding();
    S1.display("Hello world");
    S1.display(123);
}
}