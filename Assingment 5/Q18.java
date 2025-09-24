import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int i=0, firstterm=1, secondterm=2;

        System.out.println("1");
        System.out.println("2");

        while(num!=0){
            i = (firstterm * secondterm);
            System.out.println(i);
            firstterm = secondterm;
            secondterm = i;
            num--;
        }
    }
}