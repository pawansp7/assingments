import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=1; int a=1;
        while(n!=0){
            System.out.println(a);
             a = i+a;
             i++;
             n--;

             
            
        }
    }
}