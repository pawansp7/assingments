import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number");
        int x = sc.nextInt();
        System.out.println("enter second number");
        int y = sc.nextInt();
        System.out.println("chose a arthmetic operation + , - , * , / , % ");
        char n = sc.next().charAt(0);
        switch(n){
            case '+': System.out.println("result "+ (x+y)); break;
            case '-': System.out.println("result" + (x-y)); break;
            case '*': System.out.println("result" + (x*y)); break;
            case '/':
            if (y!=0)
            System.out.println("result "+ (x/y));
            else
            System.out.println("can't divide by zero"); break;
            case '%':
                if (y!=0)
                System.out.println("result "+ (x%y));
                else 
                System.out.println("can't divide by zero"); break;
                default: System.out.println("default value");



        }

    }
}