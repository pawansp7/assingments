class Employee{
    private int Id;
    private String Name;
    private int Salary;

    public void SetData(int Id, String Name, int Salary){
        this.Id = Id;
        this.Name = Name;
        this.Salary = Salary;
    }

    public void display() {
        System.out.println("Id " + Id + " Name " + Name + "  Salary " + Salary );

    }

}
class Test{
    public static void main(String args[]){
        Employee obj = new  Employee();
        obj.SetData(302512, "Pawan", 20000);
        obj.display();
    }
}