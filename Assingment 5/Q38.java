//input number 153 ----> (1*1*1 + 5*5*5 + 3*3*3 = 153)
import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();

        int n = num;
        int count =0;
        
        int temp=num;
        while(temp>0){
            temp = temp/10;
            count++;
        }

        double arm=0, rem;
        temp = num;
        while(temp>0){
            rem = temp%10;
            arm = arm + Math.pow(rem,count);
            temp = temp/10; 
        }
        if(n==arm)
        System.out.println("Armstrong");
        else
        System.out.println("Not Armstrong");
    }
}