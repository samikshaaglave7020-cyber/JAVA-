import java.io.*;
class FileCopy
{
    public static void main(String args[])
    {
        try
        {
        FileReader fr=new FileReader("pravara.txt");
        
        FileWriter fw=new FileWriter("Pagal.txt");
        
        int ch;
        while((ch=fr.read()) != -1)
        {
            fw.write((char)ch);
        }
        fr.close();
        fw.close();
        System.out.println("Data copied successfully");
        }
    
    catch(IOException e)
    {
        System.out.println(e);

    }
}
}