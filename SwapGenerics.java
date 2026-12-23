class Generic<T>
{
    T a;
    T b;
    void SwapDemo(T a, T b)
    {
        System.out.println("Before swapping:"+a+","+b);
        T temp= a;
        a=b;
        b=temp;
        System.out.println("After swapping: "+a+","+b);
    }
    
    public static void main(String args[])
    {
        Generic<Integer> int1=new Generic<>();
        Generic<String> str1=new Generic<String>();
        
        Generic<Float> flt1=new Generic<Float>();
        
        int1.SwapDemo(12,67);
        str1.SwapDemo("Samiksha","Aglave");
        flt1.SwapDemo(2.0f,8.0f);
    }
}