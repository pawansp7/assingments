import java.util.Scanner;

class Test{
    public static void main(String args[]){
        int a[] = {1,2,3,4,5};
        
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("Enter the index to be checked");
        int n = sc.nextInt();

        System.out.println("Index numbe "+n+" value is "+a[n-1]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            e.printStackTrace();
        }
    }
}