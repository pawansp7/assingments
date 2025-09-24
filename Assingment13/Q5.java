interface SamrtDevice{
    void ConnectWifi();
}
abstract class Appliance{
    private String name;
   private String power;

   public Appliance(String name, String power){
    this.name = name;
    this.power = power;
   }
    abstract void trunOn();
    abstract void trunOff();

    public void showStatus(){
        System.out.println("");
    }
    public String getName(){
        return name;
    }
    public String getPower(){
        return power;
    }
}
class Fan extends Appliance{

    public Fan(String name, String power){
        super(name, power);
    }
    public void trunOn(){
        System.out.println("Trun On");
    }
    public void trunOff(){
        System.out.println("Turn off");
    }
    public void showStatus(){
        System.out.println(getName() + getPower());
    }
}
class Light extends Appliance implements SamrtDevice{

    public Light(String name, String power){
        super(name, power);
    }
    public void trunOn(){
        System.out.println("Trun on lights");
    }
    public void trunOff(){
        System.out.println("Trun off lights");
    }
    public void ConnectWifi(){
        System.out.println("Lights connect with the WIFI");
    }
    public void showStatus(){
        System.out.println(getName() + " lights power is " + getPower() );
    }
}
class WashingMachine extends Appliance implements SamrtDevice{

    public WashingMachine(String name, String power){
        super(name, power);
    }
    public void trunOn(){
        System.out.println("Trun on Washing Machine");
    }
    public void trunOff(){
        System.out.println("Trun off Washing Machine");
    }
    public void ConnectWifi(){
        System.out.println("Washig machine is digital connect with the WIFI");
    }
    public void showStatus(){
        System.out.println(getName() + " machine power is " + getPower() );
    }
}

class Test{
    public static void main(String args[]){
        Fan f= new Fan("Bajaj", "on");
        f.trunOn();
        f.trunOff();
        f.showStatus();

        Light l = new Light("abc", "off");
        l.trunOn();
        l.trunOff();
        l.showStatus();
    }
}
