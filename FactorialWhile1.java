
import java.io.*;
class FactorialWhile1
{
public static void main(String[] args) throws IOException
  {
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));		
		
System.out.print("Enter a number to find factorial:");
int num=Integer.parseInt(br.readLine());

int fact=1;
int i=1;
while(i<=num)
{
			fact=fact*i;
			i++;
		}		
System.out.println("factorial is:"+fact);
	}
}