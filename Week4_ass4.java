import java.util.*;
public class W04_p3
{
    static class Account
    {
        private int balance;
        
        public void setbalance(int b)
        {
            balance =b;
        }
        public int getbalance()
        {
            return balance;        
    }
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int b=sc.nextInt();
        
        Account acc=new Account();
        acc.setbalance(b);
       
    System.out.println("Account balance is:"+acc.getbalance());
    sc.close();
    }
}
