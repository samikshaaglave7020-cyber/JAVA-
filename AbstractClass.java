/*Define a class ‘shape’ with abstract method compute_area(). Derive the
classes ‘circle’ and ‘rectangle’ from ‘shape’ class. Calculate the area of
circle and rectangle using Dynamic Binding. Use appropriate instance
variables and methods whenever necessary.*/
abstract class Shape
{
   abstract void compute_area();
}
class Circle extends Shape
{
    int r=3;
    public void compute_area()
    {
        double area=3.14*r*r;
        System.out.println("Area:"+area);
    }
}
class Rectangle extends Shape
{
    int a=3, b=4;
    public void compute_area()
    {
        float area=a*b;
        System.out.println("Area:"+area);
    }
}
class main
{
    public static void main(String args[])
    {
        
    Circle c=new Circle();
    Rectangle r=new Rectangle();
    c.compute_area();
    r.compute_area();
}
}