class Family
{
	Family()
	{
	    System.out.println("Name of family:Aglave Family");
	}
	
	Family(int n)
	{
	    System.out.println("Total number of members in family:"+n);
	}
	
	Family(String father, String mother)
	{
	    System.out.println("Head Members:"+father+" "+mother);
	}
	
	public static void main(String[] args)
	 {
	    Family a=new Family();
		Family b=new Family(8);
		Family c=new Family("Ram","Siya");	
	}
}