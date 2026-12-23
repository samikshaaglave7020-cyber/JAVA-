           //Static keyword

class StaticDemo
 {
     static String n="Samiksha";
     static void display()
     {
         System.out.println("static method executed..");
     }
     static
     {
         System.out.println("Static block executed..");
     }  
	public static void main(String[] args)
	 {
	     System.out.println(StaticDemo.n);
		StaticDemo s=new StaticDemo();
		s.display();
		StaticDemo.display();
	}
}