import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int number = sc.nextInt();
        int i = 1, sum=0;
        while(i <= number){
            sum = sum +i;
            i++;
        } System.out.println("sum of all numbers " +sum);
    }
}