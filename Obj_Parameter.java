//Passing object as parameter in a method

class MsgPass
{
	int roll;
	String name;
	
	MsgPass(int r, String n)
	{
	    roll=r;
	    name=n;
	}
	void Display(MsgPass s)
	{
	    System.out.println("Roll number:"+s.roll+"\nName:"+s.name);
	}
	
	public static void main(String[] args) 
	{
		MsgPass s1=new MsgPass(3, "Samiksha");
		s1.Display(s1);
	}
}