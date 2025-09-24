import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=1;
        int sum = 0;
        
        while(i<=n){
              sum = (sum*10) + 9;
              System.out.print(sum+" ");

              i++;
            
        }
       

    }
}