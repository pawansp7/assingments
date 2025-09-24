import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Input Salary");
        double salary = sc.nextDouble();

        double hra, da, grosssalary;

        if (salary<=10000){
            hra = 0.2 * salary;
            da = 0.8 * salary;

        } 
        else if(salary<=20000){
            hra = 0.25 * salary;
            da = 0.9 * salary;
        }
        else{
            hra = 0.3 * salary;
            da = 0.95 * salary;}

            grosssalary = salary+hra+da;
            System.out.println("Gross slary "+grosssalary);
        }
    }
