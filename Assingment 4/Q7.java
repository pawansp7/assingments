import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n");
        int n = sc.nextInt();
        int i=0, sum=1;
        int a=0, b=1;
            System.out.println(a);
            System.out.println(b);
            while(i<=n-2){
        
            sum = a+b;
            a=b;
            b=sum;
            System.out.println(sum);
            i++;
            
            
        }
    }
}


