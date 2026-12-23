import java.io.*;
class CreateFile
{
	public static void main(String[] args)
	 {
	     try{
	         File f1=new File("pravara.txt");
	         if(f1.createNewFile())
	         {
	             System.out.println("File created:"+f1.getName());
	         }
	         else
	         {
	             System.out.println("File already exists.");
	         }
	     }
	     catch(Exception e)
	     {
	         System.out.println(e);
	     }
	 }
}
		
	