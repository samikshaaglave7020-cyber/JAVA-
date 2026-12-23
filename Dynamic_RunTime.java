class Dynamic_RunTime
{
    int num1=10;
    int num2=29;
    void Calculate()
    {
        int add;
        add=num1+num2;
        System.out.println("Addition:"+add);
    }
}
class ChildDemo extends Dynamic_RunTime
{
    void Calculate()
    {
        int cube;
        cube=num1*num1*num1;
        System.out.println("cube is:"+cube);
    }
}
class Main
{
    public static void main(String args[])
    {
        ChildDemo C1=new ChildDemo();
        C1.Calculate();
    }
}