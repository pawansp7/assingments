import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int num = sc.nextInt();
        int n=num;
        int digit, rev=0;
        while(num>0){
            digit = num%10;
            rev = (rev*10)+digit;
            num = num/10;
        }
        if(n==rev)
        System.out.println("Palindrom");
        else 
        System.out.println("Not Palindrom");

    }
}