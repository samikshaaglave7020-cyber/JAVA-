class GarbageCollectionDemo
{
    @Override
    protected void finalize() throws Throwable
    {
        System.out.println("Garbage collector called for object:"+this);
    }
    public static void main(String args[])
    {
        GarbageCollectionDemo d1=new GarbageCollectionDemo();
        
        GarbageCollectionDemo d2=new GarbageCollectionDemo();
        d1=null;
        d2=null;
        System.gc();
  System.out.println("Memory is deallocated by using garbage collection..");
    }
}