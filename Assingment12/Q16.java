/* Create a class Person with properties (name and age) with following features.
 Default age of person should be 18.
 Aperson object can be initialized with name and age.*/

 class Person{
    private String name;
    private int age ;

    public Person(String name){
        this.name = name;
        this.age = 18;
    }
    public Person(String name, int age){
        this.name = name;
        this.age = age;
        
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public void display(){
        System.out.println("Name is "+name);
        System.out.println("Age is "+age);
    }
 }
 class TestMain{
    public static void main(String[] args) {
        Person p = new Person("Pawan");
        Person p1 = new Person("Krishna", 22);
        p.display();
        p1.display();
        System.out.println("age is " +p1.getAge());
    }
 }
