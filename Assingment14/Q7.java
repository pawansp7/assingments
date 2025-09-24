import java.util.Scanner;
class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){
    super(msg);
    }
}
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("Enter the age");
        int age = sc.nextInt();
        if(age < 18){
            throw new InvalidAgeException("Not eligible for voting");
        }
        else{
            System.out.println("You are aligible for voting");
        }
        }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}