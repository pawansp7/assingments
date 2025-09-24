import java.util.Scanner;
class Test{
    public static void  main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        char grade='a';
        System.out.println("marks");
        int marks = sc.nextInt();
        if(marks>80){
            grade='A';}
            else if(marks>=60 && marks<80){
                grade='B';}
                else if(marks>=50 && marks<60){
                    grade='C';}
                    else if(marks>=45 && marks<50){
                        grade='D';
                    } else if(marks>=25 && marks<60){
                        grade='E';
                    } else if(marks>25){
                        grade='F';
                    } 
                    System.out.println("grade " + grade);
    }
}