/* Create a class Employee with(empNo ,salary and totalSalary) with following
 Only parameterized constructor;
 totalSalary always represent total of all the salaries of all employees created.
 empNo should be auto incremented.
 display total employees and totalSalary using class method */

 class Employee{
    private static int count = 0;
    private static int totalSalary = 0;

    private int empNo;
    private double salary;
    
    public Employee(double salary){
         count++;
        this.empNo = count;
        this.salary = salary;
        this.totalSalary += salary;
    }
    public void display(){
        System.out.println("Employee No :" +empNo);
        System.out.println("Salary is "+salary);
    }
    public static void displaystus(){
        System.out.println("total empolyee is = " +count);
        System.out.println("total salary of all employes is = " + totalSalary);
    }
    
 }
 class TestMain{
    public static void main(String[] args) {
        Employee emp1 = new Employee(15000);
        Employee emp2 = new Employee(15000);
        Employee emp3 = new Employee(15000);
        Employee emp4 = new Employee(15000);
        Employee emp5 = new Employee(15000);
        emp1.display();
        emp3.display();

        Employee.displaystus();
    }
 }
