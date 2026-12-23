class Shape
 {
     void Area(int len, int wid)
     {
         System.out.println("Area of Rectangle:"+(len*wid));
     }
     void Area(float r)
     {
         System.out.println("Area of circle:"+(3.14*r*r));
     }
     void Area(int side)
     {
         System.out.println("Area of square:"+(side*side));
     }
     
	public static void main(String[] args)
	 {
		Shape s=new Shape();
		s.Area(2,5);
		s.Area(2);
		s.Area(2.3);
	}
}