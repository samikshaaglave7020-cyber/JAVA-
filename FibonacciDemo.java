import java.lang.*;
import java.io.*;
 class FibonacciDemo{
public static void main(String[] args) throws IOException

{
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

System.out.print("Enter a number to find fibonacci series:");
int n=Integer.parseInt(br.readLine());
int a=0;
int b;
for (int i=0;i<=n;i++)
{
	b=a+i;
	a=b;	
	System.out.print(a+",");			
	}
}
}