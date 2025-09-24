interface Flyable{
    void fly();
}
abstract class Animal{
    private String name;
    private int age;

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }
    abstract void eat();
    abstract void makeSound();

    public void showInfo(){
        System.out.println("Animal name is "+name+ " and her age is "+age);
    }
}
class Lion extends Animal{
    
    public Lion(String name, int age){
        super(name, age);
    }
    public void eat(){
        System.out.println("The lion is a carnivore.");
    }
    public void makeSound(){
        System.out.println("The lion Roar");
    }
}

class Elephent extends Animal{
    
    public Elephent(String name, int age){
        super(name, age);
    }
    public void eat(){
        System.out.println("Elephants eat a variety of plant material..");
    }
    public void makeSound(){
        System.out.println("The Elephent Trumpet Sound");
    }
}
class Parrot extends Animal implements Flyable{

 public Parrot(String name, int age){
        super(name, age);
    }
    public void eat(){
        System.out.println("They are herbivores.");
    }
    public void makeSound(){
        System.out.println("Her sound is a loud squawk.");
    }
    public void fly(){
        System.out.println("Parrots can also fly");
    }
}
class Test{
    public static void main(String[] args) {
        Lion l = new Lion("Bengol Tiger", 8);
        l.showInfo();
        l.eat();
        l.makeSound();
        
        Elephent ep = new Elephent("Sathi", 35);
        ep.showInfo();
        ep.eat();
        ep.makeSound();

        Parrot p = new Parrot("Lovebird", 30);
        p.showInfo();
        p.eat();
        p.makeSound();
    }
}