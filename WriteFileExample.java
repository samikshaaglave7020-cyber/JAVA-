import java.io.FileWriter;
import java.io.IOException;
class WriteFileExample
{
    public static void main(String args[])
    {
        String f1="pravara.txt";
        String data="Hello! welcome to Pravara";
        
        try
        {
            FileWriter fw=new FileWriter(f1);
            fw.write(data);
            fw.close();
            System.out.println("Successfully wrote data to the file:");
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}