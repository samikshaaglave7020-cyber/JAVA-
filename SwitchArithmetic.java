import java.lang.*;
import java.io.*;
class SwitchArithmetic {
	public static void main(String[] args) throws IOException
{
BufferedReader br=new BufferedReader(new
InputStreamReader(System.in));

 System.out.print("Enter first number:");
 int a=Integer.parseInt(br.readLine());
 System.out.print("Enter second number:");
 int b=Integer.parseInt(br.readLine());	
 
 System.out.print("Enter the case(+,-,*,/):");
 char opr=br.readLine().charAt(0);
 
 switch(opr)
 {
     case '+':
     System.out.println("Addition:"+(a+b));
     break;
     case '-':
     System.out.println("Substraction:"+(a-b));
     break;
     case '*':
     System.out.println("Multiplicationtion:"+(a*b));
     break;
     
     case '/':
     System.out.println("division:"+(a/b));
     break;
     
     default:
     System.out.println("No case is found");
 }
	}
}