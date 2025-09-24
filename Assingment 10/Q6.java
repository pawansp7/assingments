class Employee{
    private String name;
    private String jobtitle;
    private double salary;

    public Employee(String name, String jobtitle, double salary){
        this.name = name;
        this.jobtitle = jobtitle; 
        this.salary = salary;
    }
    public void updatesalary(double salary){
        this.salary = salary;
    }
    public double getsalary() {
        return this.salary;
    }
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Job Title: " + jobtitle);
        System.out.println("Salary: " + salary);
    }
}

class Test{
    public static void main(String args[]){
        Employee emp = new Employee("pawan", "Devloper", 20000);
        emp.display();
        emp.updatesalary(25000);
        System.out.println("After salary update");
        emp.display();
        double g = emp.getsalary();
        System.out.println(g);
       
        
    }
}