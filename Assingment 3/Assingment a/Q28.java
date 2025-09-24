import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("inter electricity unit");
        double unit = sc.nextDouble();

        double bill, finalbill, extra;

        if(unit<=50){
            finalbill = 0.50 * unit;
        } 
        else if(unit<=100){
            finalbill = 0.75 * unit;
        } else {
            bill = 1.20 * unit;
            extra  = bill * 0.2;
            finalbill = bill  + extra;
        }
        System.out.println("Electricity bill "+ finalbill);
    }
}