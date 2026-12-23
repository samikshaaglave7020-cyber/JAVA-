class Student 
{
	int reg_no;
	void getNo(int no)
	{
	    reg_no=no;
	}
	void putNo()
	{
	    System.out.println("Registration number:"+reg_no);
	}
}
class Marks extends Student
{
	float marks;
	void get_Marks(float m)
	{
	    marks=m;
	}
	void put_Marks()
	{
	    System.out.println("Marks are:"+marks);
	}
}
class Sport extends Marks
{
	float score;
	void getScore(float sc)
	{
	    score=sc;
	}
	void putScore()
	{
	    System.out.println("Score is:"+score);
	}
}
class Multilevel_Inheritance
{
	public static void main(String[] args) 
	{	
	Sport obj=new Sport();

	obj.getNo(728);
	obj.putNo();
	
	obj.get_Marks(52);
	obj.put_Marks();
	
	obj.getScore(829);
	obj.putScore();
	}
}