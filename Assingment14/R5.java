/*ATM PIN Validation
If the user enters a wrong PIN 3 times, throw a custom exception AccountLockedException.
Which exception handling mechanism will you use?
Should it be checked (force the programmer to handle) or unchecked?*/

import java.util.Scanner;
class AccountLockedException extends Exception {
    public AccountLockedException(String message) {
        super(message);
    }
}

class Test {
    private static final int PIN = 1234;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Enter your PIN: ");
            int entered = sc.nextInt();

            if (entered == PIN) {
                System.out.println("Access Granted!");
                return;
            } else {
                attempts++;
                System.out.println("Wrong PIN. Attempts left: " + (3 - attempts));
            }
        }

        try {
            throw new AccountLockedException("Account locked due to 3 failed attempts.");
        } catch (AccountLockedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Please contact the bank.");
    }
}
