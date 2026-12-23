import java.lang.*;
import java.io.*;
class IfElseLadder
{
 public static void main(String args[]) throws IOException
{
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

System.out.print("enter your percentage:");
Float per=Float.parseFloat(br.readLine());

if (per>=70)
{
    System.out.println("grade:A");
}
else if (per>50 && per<70)
{
    System.out.println("grade:B");
}
else if (per>45 && per<50)
{
    System.out.println("grade:C");}
 else
 {System.out.println("Fail..try next time");
}
}
}