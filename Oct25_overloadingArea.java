class Complex
 {
     int real;
     int imaginary;
     Complex(int r, int i)
     {
         real=r;
         imaginary=i;
     }
     
     Complex Substract(Complex c)
     {
         return new Complex(real-c.real, imaginary-c.imaginary);
     }
     void display()
     {
         System.out.println(real+"+"+imaginary+"i");
     }
 }
 class main
 {
	public static void main(String[] args)
	 {
    Complex c1=new Complex(12,4);
    Complex c2=new Complex(6,3);
    
    Complex result=c1.Substract(c2);
    System.out.print("Result:");
    
    result.display(); 
		
	}
}