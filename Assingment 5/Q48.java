import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter start and end number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        for(int n=a; n<=b; n++){
            for(int i=1; i<=n; i++){
                if(n%i == 0)
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}