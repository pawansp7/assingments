interface BonusEligible {
        void giveBonus(double bonusAmount);
    
}

abstract class Employee{
    private String id;
    private String name;
    private double salary;

    public Employee(){}

    public Employee(String id, String name){
        this.id = id;
        this.name = name;
    }
    public void showDetails(){
        System.out.println("ID " +id + " Employee "+name+ " Salary is "+salary);
    }
    public String getName(){
        return name;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }
    public double getSalary(){
        return salary;
    }
    abstract void CalculateSalary();


}
class FullTimeEmployee extends Employee implements BonusEligible{
    private double fixedMonthlySalary;

    public FullTimeEmployee(String id, String name, double fixedMonthlySalary){
        super(id,name);
        this.fixedMonthlySalary = fixedMonthlySalary;
    }
    public void giveBonus(double bonusAmount){
        setSalary(getSalary() + bonusAmount);
        System.out.println("Bouns of "+bonusAmount+ " added full time Employee " +getName()+" after bonus added her/his salary is "+ getSalary());
    }
    public void CalculateSalary(){
        setSalary(fixedMonthlySalary);
    }

}
class PartTimeEmployee extends Employee implements BonusEligible{
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String id, String name, int hoursWorked, double hourlyRate){
        super(id,name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    public void giveBonus(double bonusAmount){
        setSalary(getSalary()+ bonusAmount);
        System.out.println("Bonus of "+bonusAmount+" added Part Time Employee "+getName()+ "after bonus added her/his salary is "+getSalary());

    }
    public void CalculateSalary(){
        setSalary(hoursWorked * hourlyRate);
    }
}
class Intern extends Employee{
    private double stipend;
        public Intern(String id, String name, double stipend){
            super(id,name);
            this.stipend = stipend;
        }
        public void CalculateSalary(){
            setSalary(stipend);
        }
}
class Test{
    public static void main(String[] args) {
        FullTimeEmployee ftm = new FullTimeEmployee("1","pawan", 12000);
        ftm.CalculateSalary();
        ftm.showDetails();
        ftm.giveBonus(3000);
    
        PartTimeEmployee pte = new PartTimeEmployee("2","krishna", 12, 10);
        pte.CalculateSalary();
        pte.showDetails();
        pte.giveBonus(1.50);

        Intern i = new Intern("3", "sourbh", 300);
        i.CalculateSalary();
        i.showDetails();
    }
}