import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter  a number");
        int number = sc.nextInt();

        if(number % 5 ==0 && number % 11==0){
            System.out.println("number is divisible by both");

        } else {
            System.out.println("number is not divisble");
        }
    }
}