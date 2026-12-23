import java.lang.*;
import java.io.*;
class UserEmployee
{
	public static void main(String args[]) throws IOException
	{
		BufferedReader br=new BufferedReader
		(new InputStreamReader(System.in));
		
	System.out.print("Enter name Employe:");
	String name=br.readLine();
	
	System.out.print("Enter age of Employe:");
	int age=Integer.parseInt(br.readLine());
	
	System.out.print("Enter date of joining:");
	String date=br.readLine();
	
	System.out.print("Id of the Employee:");
	String id=br.readLine();		
		
	System.out.print("Salary of the Employee:");
	int sal=Integer.parseInt(br.readLine());
	}
}
