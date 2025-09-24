class Rectangle{
    private double width;
    private double height;

    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }
    public void setWidth(double width){
        this.width = width;
    }
    public void setHeight(double height){
        this.height = height;
    }

    public double getArea(){
        return width * height;
    }
    public double getPerimeter(){
        return 2 * (width + height);
    }
    public void display(){
        System.out.println("Area :"+getArea()+ " Perimeter "+getPerimeter());
    }
}

class Test{
    public static void main(String args[]){
        Rectangle R = new Rectangle(20, 35);
        R.display();
        R.setWidth(10);
        double A = R.getArea();
         double p = R.getPerimeter();
        System.out.println("Get Area " +A);
        System.out.println("Get perimeter "+p);
        R.setHeight(10);
       double a = R.getArea();
        p = R.getPerimeter();
        System.out.println("Get " + a);
        System.out.println("get " + p);
    }
}