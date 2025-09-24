import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int a = sc.nextInt();
        System.out.println("Enter Second number");
        int b = sc.nextInt();

        for(int num=a; num<=b; num++) {
            int temp = num;
             int sum = 0;
        
        while (temp > 0) {
           int digit = temp % 10;  

           int fact = 1;
            for(int i=1; i<=digit; i++){
               fact = fact *i;
            }
            
            sum = sum + fact;
            temp = temp/10;
           
        }
        if(sum==num)
        System.out.println(num);
        }
    } 
}