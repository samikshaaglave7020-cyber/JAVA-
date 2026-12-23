
import java.io.*;
class FactorialDemo
{
public static void main(String[] args) throws IOException
  {
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));		
		
System.out.print("Enter a number to find factorial:");
int num=Integer.parseInt(br.readLine());

int fact=1;
for(int i=1;i<=num;i++)
{
		fact=fact*i;
		}		
System.out.println("factorial is:"+fact);
	}
}