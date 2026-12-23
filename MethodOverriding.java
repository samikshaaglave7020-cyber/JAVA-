class Vehical
{
void Sound()
{
System.out.println("vehical's horn makes noise..");
}
}
class Car extends Vehical
{
	void Sound()
	{
	    System.out.println("car makes sound as beep beep..");
	}
}
class Main
{
	public static void main(String[] args)
 {
	Vehical v=new Vehical();
	Car c1=new Car();
	v.Sound();
	c1.Sound();
	}
}