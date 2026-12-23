import java.util.*;

public class Check_Palindrome_No
 {
	public static void main(String[] args)
	 {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter a number to check palindrome or not:");
		int n=sc.nextInt();
		int original=n;
		int reverse=0;
		
		while(n>0)
		{
		    int digit=n%10;
		    reverse=reverse*10+digit;
		    n=n/10;
		}
		if(original==reverse)
		{
		    System.out.println("Given number is palindrome..");
		}
		else
		{
		    System.out.println("Given number is not palindrome number..");
		}
		sc.close();
	}
}