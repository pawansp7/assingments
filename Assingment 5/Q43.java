import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int decimal=0, base=1, reminder;
        while(n>0){
            reminder = n %10;
            decimal += reminder * base;
            base *= 2;
            n = n/10;
        } 
        System.out.println(decimal);
       

    }
}