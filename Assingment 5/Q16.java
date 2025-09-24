import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = n * (-1);

        while(i<=n){
            if (i%3==0)
            System.out.println(i);
            i++;
        }
    }
}