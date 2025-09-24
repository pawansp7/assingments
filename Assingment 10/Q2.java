class Dog{
    private String name;
    private String Breed;

    public Dog(String name, String Breed){
        this.name = name;
        this.Breed = Breed;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setBreed(String Breed){
        this.Breed = Breed;
    }
    public void display(){
        System.out.println("name :"+name+ " \n "+" Breed "+Breed);
    }
}

class Test{
    public static void main(String args[]){
        Dog d1 = new Dog("Husky", "Siberian");
        d1.display();
        d1.setName("rocky");
        d1.display();
        d1.setBreed("jermen");
        d1.display();
        

    }
}