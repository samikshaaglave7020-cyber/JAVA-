class AgeException extends Exception
{
    AgeException(String msg)
    {
        super(msg);
    }
    public static void main(String args[])
    {
        int age=15;
        try
        {
       
        if(age<18)
        {
            throw new AgeException("Age is below 18");
        }
        System.out.println("You can vote");
    }
    
    catch(AgeException e)
    {
        System.out.println(e);
    }
}
}