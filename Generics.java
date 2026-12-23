public class Box 
{
	private int length;
	private int width;
	private int height;
	
	void getDimensions(int l, int w, int h)
	{
	    length=l;
	    width=w;
	    height=h;
	    System.out.println("length="+length+"\nwidth="+width+"\nHeight="+height);
	}
	
	void Calculate_Volume()
	{
	    int volume=length*width*height;
	    System.out.println("Volume of a box:"+volume);
	
	}
	public static void main(String[] args) {
		Box b=new Box();
		b.getDimensions(2,4,7);
		b.Calculate_Volume();
		
	}
}