import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        
        for(int n=a; n<=b; n++)
        {
            int sum=0;
            for(int i=1; i<n; i++)
            {
                if(n%i==0){
                    sum = sum+i;
                }
            }
        if(n==sum && n!=0){
            System.out.println("No is perfect "+n);
        } 
        }
    }
}