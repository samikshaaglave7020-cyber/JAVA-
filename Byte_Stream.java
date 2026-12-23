import java.io.*;
class ByteStreamDemo
{
	public static void main(String[] args)  throws IOException
	{
		FileOutputStream fout=new FileOutputStream("Pagal.txt");
		
		String msg="Welcome to our Home and i am your Didhya";
		byte[] data=msg.getBytes();
		fout.write(data);
		fout.close();
		System.out.println("Data written successfully..");
		
		FileInputStream fin=new FileInputStream("Pagal.txt");
		
		int ch;
		System.out.println("Data reading from file:");
		while((ch=fin.read()) != -1)
		{
		    System.out.print((char) ch);
		}
		fin.close();
		
	}
}