class ExceptionDemo
{
    public static void main(String args[])
    {
        try
        {
            try
            {
              int a=10; int b=0;
               int c=a/b;
              System.out.println("Division:"+c);
            }
    catch(ArithmeticException e)
    {
        System.out.println(e);
    }
        try
        {  
        String s=null;
        System.out.println(s);
        }
  catch(NullPointerException e)
    {
        System.out.println(e);
    }
    
       try
       { 
         int arr[]={12,23,42};
        System.out.println(arr[5]);
    }
       
       catch(ArrayIndexOutOfBoundsException e)
    {
        System.out.println(e);
    }
  }
     
  catch(Exception e) 
  {
    System.out.println(e);
  }
    finally
    {
        System.out.println("program ends here");
    }
    }
}