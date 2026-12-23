
import java.io.*;
class CheckPrimeFor
{
public static void main(String[] args) throws IOException
  {
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));		
		
System.out.print("Enter a number to check prime or not:");
int n=Integer.parseInt(br.readLine());

int flag=0;
for(int i=2;i<n;i++)
{
	if (n%i==0)
	{System.out.println("its not prime number");
	flag=1;
	break;
	}
}
if (flag==0)
{
	System.out.println("its a prime number");
}
	}
}