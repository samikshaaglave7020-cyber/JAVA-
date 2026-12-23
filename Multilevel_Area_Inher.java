class Calculate
  {
      double Area;
      void display()
  { 
          System.out.print("Area of ");
                }
  }
class Rectangle  extends Calculate 
 {
      void Rectangle_Area(int l, int w)
      {
          Area=l*w;
          System.out.println("Rectangle: "+Area);
      }
 }
 class Circle extends Rectangle
 {
     void Circle_Area(double r)
 {
      Area=3.14*r*r;
      System.out.println("Circle: "+Area);
 }
}    
class Main
{  
	public static void main(String[] args)
 {
 	Circle c=new Circle();
 	
 	c.display();
 	c.Rectangle_Area(3,4);
 	c.display();
 	c.Circle_Area(4);
		
	}
}