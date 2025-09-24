import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=1;
        int sum = 0;
        int totalsum=0;
        while(i<=n){
              sum = (sum*10) + 1;
              totalsum += sum;
                
              i++;
        } System.out.print(totalsum);
    }
}