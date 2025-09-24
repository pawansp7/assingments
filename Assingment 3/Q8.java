import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("classes held");
        Double classesheld = sc.nextDouble();
        System.out.println("classes attended");
        Double classesattended = sc.nextDouble();
        Double percentage = (classesattended / classesheld) * 100;
       System.out.println("percentage " +percentage);
       if(percentage>=75){
        System.out.println("you are allowed to sit");
       } else {
        System.out.println("do you have medical cause? (Y/N)");
       char  medicause = sc.next().charAt(0);
       if(medicause == 'Y'){
        System.out.println("you are allowed to sit due to medical cause");
       } else{
        System.out.println("you are not allowed to sit");
       }
       }
        

    }
}