import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
class ReadFileExample
{
    public static void main(String args[])
    {
        String FileName="pravara.txt";
        
        try
        {
            FileReader fr=new FileReader(FileName);
            BufferedReader br=new BufferedReader(fr);
            
            String line;
            System.out.println("Reading file content:\n");
            
            while((line=br.readLine())!=null)
            {
                System.out.println(line);
            }
            br.close();
            fr.close();
        }
        
        catch(IOException e)
        {
            System.out.println("An error is occured while reading file");
            e.printStackTrace();
        }
    }
}