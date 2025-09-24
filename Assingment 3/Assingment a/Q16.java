import java.util.Scanner;
class Test{
    public static void main(String args[])
    {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter tempture");
        double temp = sc.nextDouble();
        System.out.println("choise to conver 'f' / 'F' and 'c' / 'C' ");
        char n = sc.next().charAt(0);
        if (n == 'f' || n == 'F'){
            double f = (temp * 9/5)+32;
            System.out.println ("celcuis to feranite " +f );
        } if (n=='c' || n=='C') {
            double c = (temp - 32) * 5/9;
            System.out.println("feranite  to celcuis " + c);
        } else {
            System.out.println("invalid choice");
        }
    }
}