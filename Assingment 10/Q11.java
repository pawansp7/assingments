import java.util.ArrayList;
import java.util.Scanner;
class Book{
        private String title;
        private String authore;

        public Book(String title, String authore){
            this.title = title;
            this.authore = authore;

        }
        public void displayBook(){
            System.out.println("Title " + title+ " authore "+authore);

        }
}
class Library{
    ArrayList<Book>booklist = new ArrayList<Book>();

    public void addBook(Book book1){
        
        booklist.add(book1);
    }
    public void removeBook(Book book1){
        booklist.remove(book1);
    }

    public void displayallbooks(){
        for(Book element : booklist){
            element.displayBook();
        }
    }
}

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of book you want to add");
        int n = sc.nextInt();
        sc.nextLine();
        Book bookarray[] = new Book[n];
        Library lib1 = new Library();

        for(int i=0; i<n; i++){
            System.out.print("Enter the titel of book : \n");
            String title = sc.nextLine();
            System.out.println("Enter the name of authore");
            String authore = sc.nextLine();

            bookarray[i] = new Book(title, authore);

            lib1.addBook(bookarray[i]);
        }

        lib1.displayallbooks();
        System.out.println("enter the number of book you want to remove");
        int n2 = sc.nextInt();
        for(int i=0; i<n; i++){
            if(n2-1 == i){
                
                lib1.removeBook(bookarray[i]);
            }
        }
        lib1.displayallbooks();
    }
}