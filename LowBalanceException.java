import java.util.*;
public class LowBalanceException extends Exception
{
	LowBalanceException(String msg)
	{
	    super(msg);
	}
	
}
class UserDefineException
{
	public static void main(String[] args)
	 {
	     Scanner sc=new Scanner(System.in);
	     System.out.print("Enter bank balance:");
		int balance=sc.nextInt();
		try
		{
		    if(balance<2000)
		    {
		        throw new LowBalanceException("Alert...Low Balance!!!");
		    }
		    System.out.println("Balance is sufgicient");
		}
		catch(LowBalanceException e)
		{
		    System.out.println(e);
		}
	}
}