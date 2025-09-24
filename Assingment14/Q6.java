import java.util.Scanner;
import java.util.InputMismatchException;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("Enter the name");
        String s = sc.nextLine();
        System.out.println("roll no");
        int a = sc.nextInt();
        System.out.println("Name is "+s+ " roll no are "+a);
        }
        catch(InputMismatchException e){
            System.out.println("Invalid Input");
        }
        finally{
            sc.close();
            System.out.println("hamesha chalega");
        }
    }
}