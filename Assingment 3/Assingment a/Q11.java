import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        switch(num%2){
            case 0: System.out.println("even"); break;
            default: System.out.println("odd");
        }
    }
}



      


