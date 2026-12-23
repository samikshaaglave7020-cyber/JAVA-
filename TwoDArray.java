class TwoDArray
{
    public static void main(String args[])
    {
        System.out.println("Enter the marks of student:");
        
        int marks[][]={{19,73,83,93,72},
        {27,86,93,93,95},{37,93,74,64,83},
        {84,94,93,73,93},{19,83,73,83,82}
        };
        
        System.out.println("Elements from array are:");
        for(int i=0; i<5;i++)
        {
            for(int j=0;j<5;j++)
            {
                System.out.print(marks[i][j]+",");
            }
            System.out.println("");
        }
    }
}