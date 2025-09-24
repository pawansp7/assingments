import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n");
        int n = sc.nextInt();
        int i=0, sum=0;
        while(i<=n){
            System.out.println(sum);
            sum += 7;
            i++;
        }
    }
}