import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=2, count=1;
        while (count<=n){
         System.out.println(i);
            i+=2;
            count++;

        }
    }
}