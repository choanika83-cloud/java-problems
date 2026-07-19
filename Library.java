public class Library {

    public static int count = 0;
     void bookCount()
    {
        count++;
       
    }

    public static void printCount()
    {
         System.out.println(count);
    }


public static void main(String[] args)
{
    Library book1 = new Library();
    Library book2 = new Library();

    book1.bookCount();
    book2.bookCount();

    Library.printCount();
    
}
}