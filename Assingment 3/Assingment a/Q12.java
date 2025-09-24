import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a character");
        char n = sc.next().charAt(0);
        switch(n){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("volwel"); break;
                default :System.out.println ("not vowel");                 
        }
    }
}