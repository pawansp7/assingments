import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("obtain marks");
        Double obtainmarks = sc.nextDouble();
        System.out.println("total marks");
        Double totalmarks = sc.nextDouble();
        Double percentage = (obtainmarks / totalmarks) * 100;
        System.out.println("percentage = " +percentage+ "%");

    

    }
}