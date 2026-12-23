
import java.io.*;
class LeftRightShift
 {
	public static void main(String[] args) throws IOException
{
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enetr a number for shift:");
		int a=Integer.parseInt(br.readLine());
		System.out.println("left shift:"+(a<<2));
		System.out.println("right shift:"+(a>>2));
	}
}