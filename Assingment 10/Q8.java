//Write a Java program to create class called "TrafficLight" with attributes for color and duration, 
//and methods to change the color and check for red or green.


class TrafficLight{
    private String  color;
    private int duration;

    public TrafficLight(String color, int duration){
        this.color = color;
        this.duration = duration;
    }

    public void changeColor(String newcolor){
        this.color = newcolor;
        System.out.println("Traffic light change to "+this.color);
    }

    public boolean isRed(){
      return this.color.equalsIgnoreCase("Red");
}
    public boolean isGreen(){
        return this.color.equalsIgnoreCase("Green");
    }
    public String getColor(){
        return this.color;
    }
    public void setDuration(int duration){
        this.duration = duration;
    }
    public int getDuration(){
        return this.duration;
    }
}

class Test{
    public static void main(String args[]){
        TrafficLight tf = new TrafficLight("red", 30);
        
        System.out.println("intial light "+tf.getColor());
        System.out.println("duaration is "+tf.getDuration() + "second");
        System.out.println("light is red ? "+tf.isRed());
        System.out.println("light is green ? "+tf.isGreen());

        tf.changeColor("green");
        tf.setDuration(45);

        System.out.println("new color : "+tf.getColor());
       System.out.println("new duration : "+tf.getDuration() + "second");

    }
}