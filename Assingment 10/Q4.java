class Circle{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }
    public double getArea(){
        return 3.14 * radius * radius;
    }
    public double getCirumference(){
        return 2 * 3.14 * radius;
    }
    public void display(){
        System.out.println("Area "+ getArea()+ "Circumference "+getCirumference());
    }
}

class Test{
    public static void main(String args[]){
        Circle c = new Circle(3);
        c.display();
        c.setRadius(5);
        System.out.prinln(c.getArea());
        System.out.println(c.getCirumference());

    }
}