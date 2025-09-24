import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();

        int evencount=0;
        int oddcount=0;

        while(num>0){
            int rem = num%10;
            if(rem%2==0){
                evencount++;
            } else {
                oddcount++;
            }
            num = num/10;
        } 
        System.out.println("Even count :"+evencount);
        System.out.println("odd count :" +oddcount);
    }
}