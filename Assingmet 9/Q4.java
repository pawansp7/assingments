class Car{
    private String brand;
    private String model;
    private int year;

    public void SetData(String brand, String model, int year){
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
    public void setA(String brand){
        this.brand = brand;
    }
    public void setB(String model){
        this.model = model;
    }
    public void setC(int year){
        this.year = year;
    }
    public void display(){
        System.out.println("brand " + brand + " model " + model + " year " + year);

    }
}

class Test{
    public static void main(String args[]){
        Car obj = new Car();
        obj.setA("abc");
        obj.setB("aljlja");
        obj.setC(2003);
        obj.display();
        Car obj2 = new Car();
        obj2.display();
        obj2.setA("kia");
        obj2.setB("2017");
        obj2.setC(2003);
        obj2.display();
    }
}