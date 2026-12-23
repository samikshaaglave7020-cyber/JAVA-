class Main
{
    public static void main(String args[])
    {
        int arr[] = {10, 20, 30};

        String str = null;

        // Handling ArrayIndexOutOfBoundsException
        try
        {
            System.out.println("Array element: " + arr[5]);                        
        // Handling NullPointerException
       
            System.out.println(str.length());
        
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array index is out of bounds");
        }
        try
        {
            System.out.println(str.length());
        }
        catch(NullPointerException e)
        {
            System.out.println("Null value cannot be accessed");
        }

        System.out.println("Program continues...");
    }
}