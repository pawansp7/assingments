import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int  last = n%10;
        int i, sum=0;
        while(n>=10){
            n = n/10;
        }
        System.out.println(n+last);
    }
}