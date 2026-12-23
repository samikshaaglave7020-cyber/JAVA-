interface BankAccount
{
    void deposite();
    void withdraw();
}

class SavingAccount implements BankAccount
{
    int amount=3000;
   public void deposite()
    {
        System.out.println("Amount of "+amount+ " is deposite in Saving acount");
    }
    
   public void withdraw()
    {
        System.out.println("Amount of "+amount+ " is withdraw from Saving acount");
    }
}

class CurrentAccount implements BankAccount
{
    int amount=450000;
  public void deposite()
    {
        System.out.println("Amount of "+amount+ " is deposite in Current account");
    }
    
    public void withdraw()
    {
        System.out.println("Amount of "+amount+ " is withdraw from Current account");
    }
}
class main
{
    public static void main(String args[])
    {
        SavingAccount s=new SavingAccount();
        s.deposite();
        s.withdraw();
        
        CurrentAccount c=new CurrentAccount();
        c.deposite();
        c.withdraw();
    }
}