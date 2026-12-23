class A
 {
   A(int a)
   {
     System.out.println("A constructor:"+a);
   }
 }
 class B extends A
 {
     B(int a, int b)
     {
         super(a);
         System.out.println("B constructor:"+b);
     }
 }
 class C extends B
 {
     C(int a, int b, int c)
     {
     super(a,b);
     System.out.println("C constructor:"+c);
     }
 }
 class Main 
 {
     
	public static void main(String[] args) {
		
		C c1=new C(10,20,30);
	}
}