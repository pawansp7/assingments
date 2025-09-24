/* Create a class to calculate Area of circle with one data member to store the radius and another
 to store area value. Create method members
 init- to input radius from user
 calc- to calculate area
 display- to display area */
 
import java.util.Scanner;
 class CalculateArea{
    private double radius;
    private double area;
  
    public CalculateArea(double radius){
        this.radius = radius;
    }
    public double calc(){
            area =  3.14 * radius * radius;
            return area;
      
    }
    public void display(){
        System.out.println("Area of Circle is "+ area);
    }
 }
 class TestMain{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius");
        double n = sc.nextDouble();

        CalculateArea ar = new CalculateArea(n);
        ar.calc();
        ar.display();
    }
    
 }
