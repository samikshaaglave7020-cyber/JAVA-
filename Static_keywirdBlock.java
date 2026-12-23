//a block of code with "static" keyword
class Static_keywirdBlock
{
    public static void main(String args[])
{
    System.out.println("main method block..");
}
/* static block have highest priority of execution than main method, thats why static block executes first..*/
    static 
    {
        System.out.println("static block executed..");
    }
}
