import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        int i=1;
        long fact=1;
        /*long fact=1;
        while (num>1){
            fact = fact *num;
            num--;
            System.out.println(fact);
        }*/
        while(i<=num){
            fact = fact*i;
            i++;
        }  System.out.println(fact);
    }
}