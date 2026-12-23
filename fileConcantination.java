import java.io.*;

class FileConcat
{
    public static void main(String args[])
    {
        try
        {
            FileReader fr1 = new FileReader("file1.txt");
            FileReader fr2 = new FileReader("file2.txt");

            FileWriter fw = new FileWriter("output.txt");

            int ch;

            // Reading first file
            while ((ch = fr1.read()) != -1)
            {
                fw.write(ch);
            }

            // Reading second file
            while ((ch = fr2.read()) != -1)
            {
                fw.write(ch);
            }

            fr1.close();
            fr2.close();
            fw.close();

            System.out.println("Files concatenated successfully.");
        }
        catch(IOException e)
        {
            System.out.println("Error: " + e);
        }
    }
}