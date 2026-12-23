class Calculate
{
	void display()
	{
	    System.out.println("Calculations..");
	}
	
}
class Rectangle extends Calculate
{
	void Area_Rectangle(int len, int wid)
	{
	    int area=len*wid;
	    System.out.println("Area of rectangle is:"+area);
	}
}
class Circle extends Rectangle
{
	void area_Circle(float r)
	{
	    double area =3.14*r*r;
	    System.out.println("Area of circle is:"+area);
	}
	
	public static void main(String[] args) 
	{
		Circle c=new Circle();
		
		c.display();
		c.Area_Rectangle(2,4);
		c.area_Circle(2);
	}
}