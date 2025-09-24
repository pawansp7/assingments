import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a = -21;        
        int d = 3;         
         System.out.println("n th term");
        int n = sc.nextInt();   
        int term = a + (n - 1) * d;
        System.out.println("term  " + term);
    }
}