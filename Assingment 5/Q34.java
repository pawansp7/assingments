import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=1, sum=0;
        while(i<n){
            if(n%i==0){
                sum = sum+i; 
            }  i++;
        } 
        if(n==sum){
            System.out.println("No is perfect");
        } else 
        System.out.println("NOT perfect");
    }
}