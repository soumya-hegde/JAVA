package Problem_statement1;

class Bank_Account{
    public String accountNumber;
    public String accountHolderName;
    private double balance;

    public double getBalance(){
        return balance;
    }

    Bank_Account(String accountNumber, String accountHolderName, double balance){
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount>0){
            balance += amount;
            System.out.println("Deposit Successful!!, Total amount:" +balance);
        }else{
            System.out.println("Invalid!!");
        }
        
    }

    public void withdraw(double amount){
        if(amount<balance){
            balance -= amount;
            System.out.println("Wihtdraw Successful!!, Total amount:" +balance);
        }else{
            System.out.println("Insufficient!!");
        }    
    }

    public void checkBalance(){
        System.out.println("Current Balance:" +balance);
    }
    public void displayAccountDetails(){
        System.out.println("Account No: " +accountNumber+ ", Holder Name: " +accountHolderName+ ", Balance: " +balance);
    }
}
public class Bank {
    public static void main(String[] args){
        Bank_Account  account1 = new Bank_Account("12345TF", "Anil",10000.66);
        account1.deposit(2000);
        account1.withdraw(5000);
        account1.checkBalance();
        account1.displayAccountDetails();
    }
}
