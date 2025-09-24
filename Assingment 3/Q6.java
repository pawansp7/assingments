import java.util.Scanner;

class Test{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        
        int absValue = (num < 0) ? -num : num;
    
        System.out.println("Absolute value: " + absValue);
    }
}
