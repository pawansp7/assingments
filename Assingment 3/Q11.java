import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
            System.out.println("Enter age");
            int age = sc.nextInt();
            System.out.println("Enter sex (M/F)");
            char sex = sc.next().charAt(0);
            System.out.println("marital status (Y/N)");
            char marital = sc.next().charAt(0);
            if(sex=='f'){
                System.out.println("work only in urban areas");
            } else{
                if(sex=='M'){
                    if(age>20 && age<40){
                        System.out.println("He may work  anywhere");
                    } if(age>40 && age<60){
                        System.out.println("he will work in urban areas only");
                    
                    } else System.out.println("error");
                }
            }

        }
}