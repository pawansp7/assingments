import java.util.Scanner;
class Test{
    public static void main(String args [])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("classes held");
        float classesheld = sc.nextFloat();
        System.out.println("classes attended");
        float classesattended = sc.nextFloat();
        float percentage = (classesattended / classesheld) * 100;
        if(percentage>=75){
            System.out.println("Student is allowed to sit in exam " + percentage);

        } else System.out.println("Student is not allowed to sit in exam " + percentage);
    }
}