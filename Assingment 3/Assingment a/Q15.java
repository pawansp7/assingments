import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("eneter a year");
        int y = sc.nextInt();
        
        if(y%4==0){
            System.out.println("This is leap year");

        } else if(y%400 ==0){
            System.out.println("This is century year");

        } else {
            System.out.println("this is not leap year");
        }
    }
}