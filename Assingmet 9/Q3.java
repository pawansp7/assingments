class BankAccount{
    private int accountNumber;
    private String  holderName;
    private int balance;

    public void setData(int accountNumber, String holderName, int balance){
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    public void setBalance(int balance){
        this.balance = balance;
    }
    public void setName(String holderName){
        this.holderName = holderName;
    }
    // public void setA(int accountNumber){
    //     this.accountNumber = accountNumber;
    // } 
    // public void setB(String holderName){
    //     this.holderName = holderName;
    // }
    // public void setC(int Balance){
    //     this.Balance = Balance;
    // }
    // public  int getC(){
    //     return this.Balance;
    // }
    public void display(){
    System.out.println("Balance " + this.balance );
    System.out.println("Holder name: " + this.holderName);
    System.out.println("Account number: " + this.accountNumber);
}
}

class Test{
    public static void main(String args[]){
        BankAccount obj1 = new BankAccount();
        BankAccount obj2 = new BankAccount();
        BankAccount obj3 = new BankAccount();

        obj1.setData(12, "Siddhi", 1200);
        obj2.setData(13, "Saniya", 300);
        obj3.setData(14, "Saniya", 120);

        obj1.display();
        obj2.display();
        obj3.display();

        obj3.setName("Mahima");
        obj3.display();

        

        setData(4, 5);
    }
   
   
}