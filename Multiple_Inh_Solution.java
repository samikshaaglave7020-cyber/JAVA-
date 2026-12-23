interface First
 {
     void Calculate();
 }
 
 interface Second 
 {
     abstract void Calculate();
 }
 class Multiple_Inheritance implements First, Second 
 {
    
     int a=10;
     int b=20;
     @Override
     public void Calculate()
     {
         int sum=a+b;
         System.out.println("Addition is: "+sum);
     }
 }
 class Main
 {
	public static void main(String[] args) {
	Multiple_Inheritance m1=new Multiple_Inheritance();
	m1.Calculate();
		
	}
}