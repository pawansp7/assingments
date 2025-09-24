class Person{
        private String name;
        private int age;

        public Person(String name, int age){
            this.name = name;
            this.age = age;
        }

        public Person(){}

        public void display(){
            System.out.println("name :" +this.name+ "\n"+  " age :"+this.age);
        }
}
class Test{
    public static void main(String args[]){
        Person p1 = new Person("Pawan", 21);
        Person p2 = new Person("krsihna", 24);
        p1.display();

    }
}

