import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        int temp = num;

        int sum = 0, digit;
        while(num!=0){
            digit = num % 10;  

           int fact = 1;
            for(int i=1; i<=digit; i++){
               fact = fact *i;
            }
            
            sum = sum + fact;
            num = num/10;
           
        }
        if(temp==sum)
        System.out.println("Strong number");
        else 
        System.out.println("not strong");
    } 
}