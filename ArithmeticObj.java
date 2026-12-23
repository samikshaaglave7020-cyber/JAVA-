import java.lang.*;
 class ArithmaticObj
 {
  int a=10;
  int b=2;
  int add, sub, mul, div;
 
  void calculate()
 {
  add=a+b;
  sub=a-b;
  mul=a*b;
  div=a/b;
System.out.println("Addition is:"+add);
System.out.println("Substraction is:"+sub);
System.out.println("Multiplication is:"+mul);
System.out.println("Division is:"+div);	
		}
public static void main(String[] args) 
{
		ArithmaticObj a1=new ArithmaticObj ();
		a1.calculate();
}		
}
