import java.util.Scanner;
class Circle{
    private double area;
    private double cirrcumference;
    private double radius;

    public void setData(){
        this.area = area;
        this.cirrcumference = cirrcumference;
        this.radius = radius;
    }
    public void setA(double radius){
        this.radius = radius;
    }
    public double getA(){
        return (3.14 * radius * radius);
    }
    public double getB(){
        return (2*3.14*radius);
    }

}

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter radius");
        int radius = sc.nextInt();

        Circle obj = new Circle();
        obj.setA(radius);
        System.out.println("Area " + obj.getA());
        System.out.println("circum " + obj.getB());

    }
}