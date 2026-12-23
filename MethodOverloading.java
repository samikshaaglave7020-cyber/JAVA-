class MethodOverloading
{
void deposite(int salary, int bonus)
{
	System.out.println("Total deposite added in account:₹"+(salary+bonus));
}
void deposite(double balance )
{
System.out.println("Available balance:"+balance);
}
public static void main(String[] args)
 {
MethodOverloading m1=new MethodOverloading();

m1.deposite(73000, 800);
m1.deposite(289000.73);
	}
}