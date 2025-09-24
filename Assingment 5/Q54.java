import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter start number");
        int a = sc.nextInt();
        System.out.println("Enter End number");
        int b = sc.nextInt();

        int i=a;
        while (i<=b){
            if(i%2==0)
            System.out.println(i);
            i++;
            
        }
    }
}