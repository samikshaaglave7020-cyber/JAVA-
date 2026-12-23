
import java.io.*;
class IfElse
 {
	public static void main(String[] args) throws IOException
{
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

System.out.print("enetr a number:");
int a=Integer.parseInt(br.readLine());
if (a>=0)
{
	System.out.println("Positive number");
}
else
{System.out.println("negative number..");}

System.out.print("enter age:");
int age=Integer.parseInt(br.readLine());
if (age>18)
{System.out.println("able to vote..");}
else{
	System.out.println("cannot vote, try next time");
}
	}
}