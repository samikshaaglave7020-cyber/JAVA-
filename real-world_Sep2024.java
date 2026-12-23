class Fruit
{
	String name;
	String colour;
	int price;
	Fruit()
	{
	    this.name="lemon";
	    this.colour="Pink";
	    this.price=29;
	 
	}
	
	void display()
	{
	    System.out.println("name of fruit is:"+name+"\ncolur:"+colour+"\nprice: "+price);
}

public static void main(String args[])
{
    Fruit s=new Fruit();
    s.display();
}
}