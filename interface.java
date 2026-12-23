import java.lang.*;
import java.util.*;
interface Calculate_Demo
{
    /*int Get_Value()
    {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number:");
    int n=sc.nextInt();
    return n;
    }*/
    abstract void calculate();
}

class FactDemo implements Calculate_Demo
{
   public void calculate()
    {
     int n=4;
    int fact=1;
    for(int i=1;i<=n;i++)
    {
        fact=fact*i;
    }
    System.out.println("factorial : "+fact);
}
}

class Even_Odd implements Calculate_Demo
{
   int n=20;
  public void calculate()
    {
    if(n%2==0)
    {
        System.out.println(n+" is even number ");
    }
    else
    {
        System.out.println(n+" is a odd number");
    }    
    }
}

class PrimeDemo implements Calculate_Demo
{
    	int n=7;
    	public void calculate()
    	{
		int count=0;
		for(int i=2;i<n;i++)
		{
		    if(n%i==0)
		{ 
		count++;
		}
		}
		if(count==2)
		{
		    System.out.println(n+" is a prime not  number..");
		}
		else
		{
		    System.out.println(n+" is  a prime number..");
	}
}
}
    class main
    {
	public static void main(String[] args) {
		FactDemo f=new FactDemo();
		Even_Odd e=new Even_Odd();
		PrimeDemo p=new PrimeDemo();
		f.calculate();
		e.calculate();
		p.calculate();
	}
}