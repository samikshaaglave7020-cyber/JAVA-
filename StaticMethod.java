//example of static keyword with Methods
import java.lang.*;
class StaticMethod 
 {
static void myStaticMethod()
{
		System.out.println("Static methods can be called without creating objects..");
}
public void myPublicMethod()
{
		System.out.println("Public methods must be called by creating objects first..");
}
public static void main(String args[])
{
		//StaticMethod.myStaticMethod();
		StaticMethod s1=new StaticMethod();
		s1.myPublicMethod();
		StaticMethod.myStaticMethod();	
			
	}
}