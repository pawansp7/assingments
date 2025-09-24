import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a integer between 1 to 7");
        int integer = sc.nextInt();
        System.out.println(integer);
        if(integer == 1){
            System.out.println("monday");
        } else if(integer==2){
            System.out.println("tuesday");
        } else if(integer==3){
            System.out.println("wednesday");
        } else if(integer==4){
            System.out.println("thursday");
        } else if (integer==5){
            System.out.println("firday");

        } else if (integer==6){
            System.out.println("satruday");

        } else if (integer==7){
            System.out.println("sunday");
        }

    }
}