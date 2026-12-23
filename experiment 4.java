import java.util.*;
import java.lang.*;
abstract class Shape
 {
    Scanner sc=new Scanner(System.in);
     
     abstract void Calculate_Area();
     }   
     
 class Triangle extends Shape
 {
    void Calculate_Area()
   {  
    System.out.print("Enter height:");
     double height=sc.nextDouble();
     
     System.out.print("Enter base:");
     double base=sc.nextDouble();
     
     double area=0.5*base*height;
      
     System.out.println("Area of triangle:"+area);
     }
 }
class Rectangle extends Shape
 {
          void Calculate_Area()
     {
       System.out.print("Enter length:");
     double length=sc.nextDouble();
     
     System.out.print("Enter width:");
     double width=sc.nextDouble();
 
         double area=length*width;
         System.out.println("Area of Rectangle: "+area);
     }
     
	public static void main(String[] args)
	 {
	     Triangle t1=new Triangle(); 
	     Rectangle r1=new Rectangle();
		
		t1.Calculate_Area();
		r1.Calculate_Area();				
	}
}