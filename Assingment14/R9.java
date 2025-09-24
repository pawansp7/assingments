/*Online Library System
A student is trying to issue more books than the limit (say, 3).
Should you handle it with a business rule check or by throwing a custom exception MaxBooksIssuedException?
Justify your answer.*/
import java.util.ArrayList;

class MaxBooksIssuedException extends Exception{
      public MaxBooksIssuedException(){
        super("you can issue more than tree book");
      }
}
class Library{
    private ArrayList<Book> user;
    private static int booklimit = 3;

    public Library(){
        user = new ArrayList<Book>();
    }
    public void issueBook(Book p)throws MaxBooksIssuedException{

            if(this.user.size() < booklimit){
            user.add(p);
            p.dispaly();
            System.out.println("Book issued");
            }
            else{
            throw new MaxBooksIssuedException();
        }     
    }
    }

class Book{
    String bookname;
    String authorname;

    public Book(String bookname, String authorname){
        this.bookname = bookname;
        this.authorname = authorname;
    }
    public void dispaly(){
        System.out.println("Book name is "+bookname);
        System.out.println("Book authore is "+authorname);
    }
}
class Test{
    public static void main(String args[]){
        
        Book b1 = new Book("motivation", "abc");
        Book b2 = new Book("motivation", "abc");
        Book b3 = new Book("motivation", "abc");
        Book b4 = new Book("motivation", "abc");

        Library lib = new Library();
        try{
        lib.issueBook(b1);
        lib.issueBook(b2);
        lib.issueBook(b3);
        lib.issueBook(b4);
        }
        catch(MaxBooksIssuedException e){
            System.out.println(e.getMessage());
        }





    }

}