import java.util.ArrayList;
import java.util.Scanner;
class Book{
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn){
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
    public Book(){};
    public String getfullDetails(){
        return title+" "+author+" "+isbn;
    }
}

class Collection{
       private ArrayList<Book> al = new ArrayList<Book>();

        public void addBook(Book book){
            al.add(book);
        }
        public void removeBook(Book book){
            al.remove(book);
        }
        public void display(){
            for(Book book : al){
                System.out.println(book.getfullDetails());
            }
        }
}

class Test{
    public static void  main(String args[]){
        Scanner sc = new Scanner(System.in);
        Book[] booksArray = new Book[5];
        Collection c = new Collection();

         for(int i=0; i<5; i++){
        System.out.println("Enter book title");
        String title = sc.next();
        System.out.println("Enter the authore");
        String author = sc.next();
        System.out.println("Enter isbn no.");
        String  isbn = sc.next();


        booksArray[i] = new Book(title, author, isbn);
        c.addBook(booksArray[i]);
        }
        c.display();
        System.out.println("______________________________________________");
        c.removeBook(booksArray[4]);
        c.display();
        }
    }
