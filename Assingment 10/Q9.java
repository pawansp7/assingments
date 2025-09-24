class Employee{
    private String name;
    private int salary;
    private String hiredate;
    private int hireyear;

    Employee(){}

   public Employee(String name, int salary, String hiredate, int year){

        this.name = name;
        this.salary = salary;
        this.hiredate = hiredate;
        this.hireyear = year;
   }
   public int getyear(){
    return this.hireyear;
   }
    public int yearOfService(){
      return (2025 - this.getyear());
    }

    public void Display(){
        System.out.println(name+" "+salary+" "+hiredate+" "+hireyear);
    }

}

class Test{
    public static void main(String args[]){
        Employee emp = new Employee("pawan", 15000, "25-08-",2000);
        
        emp.Display();
       int year = emp.yearOfService();
       System.out.println("year of serivce "+ year);
    }
}