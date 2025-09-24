
/*1. Banking System – Insufficient Balance
You are building a banking system. A user tries to withdraw more money than available in their account.
Which exception would you throw?
Will you use a checked or unchecked exception? Why?
Write a custom exception InsufficientBalanceException.*/

class InsufficientBalanceException extends Exception{
        InsufficientBalanceException(String msg){
            super(msg);
        }
}
class Bank{
    private double balance = 0.0;

    public Bank(){}

    public void depositAmount(double amount){
            this.balance += amount;
            System.out.println("Deposit sucessfully "+amount);
            System.out.println("Your balance is "+this.balance);
    }
    public void withdrawAmount(double amount)throws InsufficientBalanceException{
        if(amount > balance){
            throw new InsufficientBalanceException("insuficent balance you cant withdraw");
        }
        else{
        this.balance -= amount;
        System.out.println("Withdraw succesfully "+amount);
        System.out.println("your balance is "+this.balance);
        }
    }
   
}
class Test{
    public static void main(String args[]){
        Bank icici = new Bank();
        icici.depositAmount(2000);

       try{
        icici.withdrawAmount(20000);
       }
       catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
       }

    }
}