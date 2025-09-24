import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int num = sc.nextInt();
        boolean n = false;
        for(int i=2; i<=num/2; i++){
            if (num%i==0) 
            {
                System.out.println("not prime");
                n=true;
                break;

            } 
        } 
        if (!n){
            System.out.println("Prime");
        }

    }
}