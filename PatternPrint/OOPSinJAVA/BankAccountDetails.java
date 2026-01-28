public class BankAccountDetails{
  public static void main(String[] args) {
      BankAccount a = new BankAccount("Krishna",37848497);
      a.getInitialDetails();
      a.deposit(1000);
      a.withdraw(500);
      a.getDetails();
  }
}

class BankAccount{
  String AccountHoldername;
  int accountNumber;
  int balance;

    public BankAccount(String name,int accountNumber) {
        this.AccountHoldername = name;
        this.accountNumber = accountNumber;
        this.balance = 0;
    }

    void getInitialDetails(){
      System.out.println("AccountHoldername : " + AccountHoldername);
      System.out.println("accountNumbe is : " + accountNumber);
      System.out.println("Total Balance : " +balance);
    }

    void deposit(int amount){
        balance += amount;
        System.out.println("Deposited amount : " + amount);
    }

    void withdraw(int amount){
        if(balance > 0 && balance >=amount ){
          balance -= amount;
          System.out.println("Withdraw amount : " + amount);
          
        }
        else {
          System.out.println("withdrawal is not possible" );
        }
    }

    void getDetails(){
      System.out.println("Total Balance : " +balance);
      System.out.println("              Thanks You , Visit Again");
    }

  
}