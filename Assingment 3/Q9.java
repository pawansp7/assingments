import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a character");
        char character = sc.next().charAt(0);
        if(character >= 'a' && character <= 'z'){
            System.out.println("the character is lowercase " + character);
        } else if(character >= 'A' && character <= 'Z'){
            System.out.println("the character is upercase " + character);
            } else System.out.println("Enter a charactet value"); 
            
    }
}