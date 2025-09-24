import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a nymber");
        int number = sc.nextInt();
        int i = 1;
        while (i <= number){
            System.out.println(i*i);
            i++;
        }
    }
}