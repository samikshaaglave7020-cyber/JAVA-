import java.io.*;
class chshgj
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
		        System.out.println("File already exists");
	}
	
	System.out.println("Path:"+f1.getAbsolutePath());
	System.out.println("Readable:"+f1.canRead());
	System.out.println("Writeable:"+f1.canWrite());
	System.out.println("Is file exist:"+f1.exists());
	
	if(f1.delete())
	{
	    System.out.println("File deleted successfully");
	}
	else
	{
	    System.out.println("Unable to delete the file");
	}
		}
		
		catch(Exception e)
		{
		    System.out.println("Error occured");
		}
	 }
}
	
	
