import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter two number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        
        for(int n=a; n<=b; n++){
                int temp = n;
                int digit, rev=0;

            while(temp>0){
                digit = temp%10;
            rev = (rev*10)+digit;
            temp = temp/10;
            }
            if(n==rev)
        System.out.println(n + "is Palindrom");
        }

    }
}