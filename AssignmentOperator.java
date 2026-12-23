import java.lang.*;
class AssignmentOperator
{
    public static void main(String args[])
{
float a=10;
float b=3;
System.out.println("simple assignment:"+(a=b));
System.out.println("add & assing:"+(a+=b));
System.out.println("sub & assign:"+(a-=b));
System.out.println("multi& assign:"+ (a*=b));
System.out.println("divide & assign:"+(a/=b));
}
}