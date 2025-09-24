import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int i, sum=0;
        while(n>0){
           i = n%10;
            sum = sum + i;
            n = n/10;
        }
        System.out.println(sum);
    }
}