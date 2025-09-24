import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();

        for(int i=0; i<=num; i++){
            int limit = num-i;
            
            if(i%2==0) {
                for (int j=1; j<=limit; j++){
                    System.out.print(j);
                }
            }
            else {
                for (int j=limit; j>=1; j--){
                    System.out.print(j);
                }
            }
            System.out.println();

        }
}
}