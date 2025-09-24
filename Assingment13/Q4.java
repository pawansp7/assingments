interface LoanEligible{
    void checkLoanEligibility();
}
abstract class BankAccount{
    private String accountNumber;
    private double balance;

    public BankAccount(){}

    public BankAccount(String accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    abstract void deposit(double amount);
    abstract void  withdraw(double amount);

    public void showBalance(){
        System.out.println("Your Account Balance is "+balance);

    }
    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
}
class SavingAccount extends BankAccount implements LoanEligible{

    public SavingAccount(String accountNumber, double balance){
        super(accountNumber,balance);
    }
    public void deposit(double amount){
        setBalance(getBalance() + amount);
        System.out.println(amount + " is deposit succesfully your current balance iS "+getBalance());
    }
    public void withdraw(double amount){
        if(getBalance()  > 1000){
            setBalance(getBalance() - amount);
            System.out.println("you withdrawl your amount succesfully "+ getBalance());
        }
        else {
            System.out.println("you can't withdrwal you amount min balance required 1000 "+getBalance());
        }
    }
    public void checkLoanEligibility(){
        if(getBalance() > 20000){
            System.out.println("you are eligible to loan");
        }
        else {
            System.out.println("you are not eligible to loan your balance "+ getBalance()+ " is not suficeint for loan requierment");
        }
    }

}
class CurrentAccount extends BankAccount{

    public CurrentAccount(String accountNumber, double balance){
        super(accountNumber, balance);
    }
    public void deposit(double amount){
        setBalance(getBalance() + amount);
        System.out.println("your balance is sucesfully deposit " +getBalance());
    }
    public void withdraw(double amount){
        if(getBalance() > 0){
        setBalance(getBalance() - amount);
        System.out.println("you withdrawl your amount succesfully "+ getBalance());
        }
        else {
            System.out.println("your acount balance is sufficent "+getBalance());
        }
    }
}

class Test{
    public static void main(String args[]){
        SavingAccount BOI = new SavingAccount("BKID993710110009077", 15000);
        BOI.deposit(2000);
        BOI.showBalance();
        BOI.withdraw(10000);
        BOI.showBalance();
        BOI.checkLoanEligibility();
        BOI.deposit(25000);
        BOI.checkLoanEligibility();
    }
}