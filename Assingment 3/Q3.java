import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int salary, yearofservice;
        System.out.println("salary");
        salary = sc.nextInt();
        System.out.println("year of service");
        yearofservice = sc.nextInt();
        int bonus = (salary / 100) * 5;
        int totalsalary = salary + bonus;
        if(yearofservice > 5){
            System.out.println("total salary " +bonus);
        } else 
        System.out.println("salary " +salary);
    }
}