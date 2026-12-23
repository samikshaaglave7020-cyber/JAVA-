class Complex
{
    int real1, real2;
    int imag1,imag2;
    
    Complex()
    {
        this.real1=0;
        this.imag1=0;
        this.real2=0;
        this.imag2=0;
    }
    Complex(int temReal1, int temImg1, int temReal2, int temImg2)
    {
        this.real1=temReal1;
        this.imag1=temImg1;
        this.real2=temReal2;
        this.imag2=temImg2;
        
        System.out.println("First complex number is:"+real1+"+"+imag1+"i");
        System.out.println("First complex number is:"+real2+"+"+imag2+"i");
        
        int realSum=real1+real2;
        int imagSum=imag1+imag2;
        System.out.println("Sum of complex number is:"+realSum+"+"+imagSum+"i");
        
         int realSub=real1-real2;
        int imagSub=imag1-imag2;
        System.out.println("Sum of complex number is:"+realSub+"+"+imagSub+"i");
        
        int realMul=real1*real2;
        int imagMul=imag1*imag2;
        System.out.println("Sum of complex number is:"+realMul+"+"+imagMul+"i");
        
        int realDiv=real1/real2;
        int imagDiv=imag1/imag2;
        System.out.println("Sum of complex number is:"+realDiv+"+"+imagDiv+"i");
        
    }
   
   public static void main(String args[])
        {
            Complex c1=new Complex();
            Complex c2=new Complex(12,4,6,3);
        }
}