import java.util.Scanner;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        try
        {
            System.out.print("Enter month number: ");
            int month = sc.nextInt();

          //  int month = Integer.parseInt(str);

            if(month < 1 || month > 12)
            {
                throw new NumberFormatException("wrong month");
            }

            System.out.println("Month number: " + month);
        }
        catch(NumberFormatException e)
        {
            System.out.println(e);
        }

        sc.close();
    }
}