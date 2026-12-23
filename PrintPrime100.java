import java.lang.*;
class PrintPrime100
{
    public static void main(String args[])
 {
  for(int n=2;n<=100;n++)
  {
      boolean isprime=true;
      for(int i=2;i<n;i++)
      {
          if (n%i==0)
          {
              isprime=false;
              break;
          }
          
      }
      if (isprime==true)
      {System.out.println(n);
      }
  }
 }
}
          