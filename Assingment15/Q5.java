//WAP to enter mobile of user and check wheter it is valid or invalid.
  // [length must be 10, all letter must be digit]

import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mob number");
        String s = sc.nextLine();

        char[] ch = s.toCharArray();

        boolean isValid = true;

         if(s.length() != 10){
            isValid = false;
         }
         else{
            for(char el : ch){
                if(!Character.isDigit(el)){
                    isValid = false;
                    break;
                }
            }
         }
         if(isValid){
            System.out.println("valid number");
         }
         else{
            System.out.println("not valid ");
         }
    }
}