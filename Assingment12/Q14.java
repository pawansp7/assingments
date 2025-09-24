/*  Create a class MathOperation with two data member X and Y to store the operand and third
 data member R to store result of operation.Create method members
 init- to input X and Y from user
 add- to add X and Y and store in R
 multiply- to multiply X and Y and store in R
 power- to calculate X Y and store in R
 display- to display Result R */

 import java.util.Scanner;
 class MathOperation{
    private double X;
    private double Y;
    private double R;

    public MathOperation(double X, double Y){
        this.X = X;
        this.Y = Y;
    }
    public void add(){
        R = X + Y;
    }
    public void multiply(){
        R = X * Y;
    }
    public void power(){
        R = Math.pow(X, Y);

    }
    public void display(){
        System.out.println("Result =" + R);
    }
 }
 class TestMain{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of X");
        double x = sc.nextDouble();
        System.out.println("Enter the value of Y");
        double y = sc.nextDouble();

        MathOperation m = new MathOperation(x, y);
        m.add();
        m.display();
        m.multiply();
        m.display();
        m.power();
        m.display();
    }
 }
