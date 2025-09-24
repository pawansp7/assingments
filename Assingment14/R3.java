/*Online Exam System
A student enters their roll number (integer), but by mistake they enter "abc".
Which exception will occur?
How can you catch it and ask them to re-enter?
Can you use a loop to keep asking until they enter valid input?*/
import java.util.InputMismatchException;
import java.util.Scanner;

class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rollNumber = 0;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Enter your roll number: ");
                rollNumber = sc.nextInt();  
                valid = true;  
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number only.");
                sc.nextLine(); 
            }
        }

        System.out.println("Roll number accepted: " + rollNumber);
    }
}

