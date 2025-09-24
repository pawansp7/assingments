import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a year");
        float year = sc.nextFloat();
        if(year / 4){
            System.out.println("this is leap year" + year);
         if(year / 400){
            System.out.println("this is leap centuary" + year);
        } else {
            System.out.println("this is not leap centuary" + year);
        } } else {
            System.out.println("this is not leap year " +year);
        }
    }
}