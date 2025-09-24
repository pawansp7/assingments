 class Airplane{
    private int flightNumber;
    private String destination;
    private double departureTime;
    private double currentTime;

    public Airplane(int flightNumber, String destination, double departureTime, double currentTime){
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.currentTime = currentTime;
    }

    public void flightStatus(){
        if(departureTime == currentTime){
            System.out.println("Flight is on time");
            display();
        }
        else if(departureTime > currentTime){
            System.out.println("Flight is dealyed");
            display();
        }
        else {
            System.out.println("Flight is early");
            display();
        }
    }

    public void display(){
        System.out.println("Flight number is : " + this.flightNumber);
        System.out.println("Flight Destination : " + this.destination);
        System.out.println("Flight departure time : " + this.departureTime);
    }
 }

 class Test{
    public static void main(String args[]){
        Airplane ar = new Airplane(102, "Gao", 10.12, 8.36);
        ar.flightStatus();
    }
 }