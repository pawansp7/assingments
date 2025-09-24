import java.util.Scanner;
class Rectangle{
    private double length;
    private double width;

    public void setData(double length, double width){
        this.length = length;
        this.width = width;
    }
    public void setA(double length){
        this.length = length;
    }
    public void setB(double width){
        this.width = width;
    }
    public double getA(){
        return (length * width);
    }

}

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length");
        double length = sc.nextDouble();
        System.out.println("Enter width");
        double width = sc.nextDouble();

        Rectangle obj = new Rectangle();
        obj.setA(length);
        obj.setB(width);

        System.out.println("Area " + obj.getA());

    }
}