class Static_CompileTime
{
    int cube;
    void Calculate(int n1,int n2)
    {
        System.out.println("Addition:"+(n1+n2));
    }
    void Calculate(int num)
    {
        cube=num*num*num;
        System.out.println("Cube is:"+cube);
    }
    public static void main(String args[])
    {
        StaticDemo obj=new StaticDemo();
        obj.Calculate(28,93);
        obj.Calculate(3);
    }
}