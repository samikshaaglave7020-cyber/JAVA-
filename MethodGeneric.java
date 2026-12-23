class GenericMethod{
	
	static <T> void display(T data)
	{
	    System.out.println(data);
	}
	
	public static void main(String[] args) {
		
		display(100);
		display("samiksha");
	}
}