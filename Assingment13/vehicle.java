interface Chargeble{
    public void chargeBattery();
}
abstract class Vehicle{
       private String registrationNumber;

    public  Vehicle(String rno){
    this.registrationNumber = rno;
      }

       public abstract void start();
        public abstract void stop();

       public void displayInfo(){
        System.out.println("Register number");
       }

       public String getRegistrationNumber(){
        return registrationNumber;
       }

}
class Car extends Vehicle{
    public Car(String rno){
      super(rno);
   }
    public void start(){
        System.out.println("Car " +getRegistrationNumber()+ " Stating with petrol engine....");
    }
    public void stop(){
        System.out.println("Car " +getRegistrationNumber()+" Stopped");
    }
}
class Truck extends Vehicle{
    public Truck(String rno){
        super(rno);
    }
    public void start(){
        System.out.println("Truck "+ getRegistrationNumber() + " Starting with diesel engine....");
    }
    public void stop(){
        System.out.println("Truck "+ getRegistrationNumber()+ " Stopped");
    }
}
class ElectricBike extends Vehicle implements Chargeble{
    public ElectricBike(String rno){
        super(rno);
    }
    public void start(){
        System.out.println("Stating silently.....");
    }
    public void chargeBattery(){
        System.out.println("Electric Bike " +getRegistrationNumber()+ " Battery charging...");
    }
    public void stop(){
        System.out.println("Electric Bike " +getRegistrationNumber()+ " stopped");
    }
}
class ElectricCar extends Vehicle implements Chargeble{
    public ElectricCar(String rno){
        super(rno);
    }
    public void start(){
        System.out.println("Electric Car " +getRegistrationNumber()+ " Stating Silently...");
    }
    public void chargeBattery(){
        System.out.println("Battery charging....");
    }
    public void stop(){
        System.out.println("Electric Car " +getRegistrationNumber()+ " stopped.");
    }
}
class Test{
    public static void main(String args[]){
        Car cr = new Car("123");
        cr.start();
        cr.stop();


        Truck t = new Truck("456");
        t.start();
        t.stop();

        ElectricBike eb = new ElectricBike("789");
        eb.start();
        eb.stop();
        eb.chargeBattery();


        ElectricCar ec = new ElectricCar("12345");
        ec.start();
        ec.stop();
        eb.chargeBattery();

        
        
       
        
        

    }
}