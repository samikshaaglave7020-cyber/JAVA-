import java.util.*;
class Array_1D
{
	public static void main(String args[])
	{
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter no. of elements i n array:");
	    int n=sc.nextInt();
	    
	    int arra[]=new int[n];
	    
	    System.out.println("enter the elements:");
	    for(int i=0; i<n;i++)
	    {
	        arra[i]=sc.nextInt();
	    }
	    System.out.println("inserted elements are:");
	    
	      for(int i=0; i<n;i++)
	      {
	          System.out.println("array elements are:"+arra[i]);
	      }
	      sc.close();
	}
}