//WAP To enter name of user and check whether it valid name or not.
import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String s = sc.nextLine();

        char[] ch = s.toCharArray();

        boolean isValid = true;

         if(s.isEmpty()){
            isValid = false;
         }
         else{
            for(char el : ch){
                if(!Character.isLetter(el) && el != ' '){
                    isValid = false;
                    break;
                }
            }
         }
         if(isValid){
            System.out.println("valid name");
         }
         else{
            System.out.println("not valid");
         }
    }
}