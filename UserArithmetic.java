import java.lang.*;
import java.io.*;
class UserArithmetic
{
   public static void main(String args[])  throws IOException
    {
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    
 System.out.print("Enter value of a:");
 int a=Integer.parseInt(br.readLine());
    
 System.out.print("Enter value of b:");
 int b=Integer.parseInt(br.readLine());
 int add=a+b;
 int sub=a-b;
 int mul=a*b;
 int div=a/b;
 System.out.println("_____Calculations_____");
 System.out.println("Addition is:"+add);
 System.out.println("Substraction is:"+sub);
 System.out.println("Multiplication is:"+mul);
 System.out.println("Division is:"+div);
    }
}