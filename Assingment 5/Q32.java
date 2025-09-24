import java.util.Scanner;
 class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char upper = 'A';
        

        int i=1;
        while(i<=n){
            if(i%2==0){
                System.out.print(Character.toLowerCase(upper)+"\t");
            } 
            else 
            System.out.print(upper+"\t");
            i++;
            upper++;
        }
    }
 }