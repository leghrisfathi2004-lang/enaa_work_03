public class BankAccount {
    double accountNumber;
    double balance;

    public BankAccount(double number, double montant){
        accountNumber = number;
        balance = montant;
    }

    public void deposit( double amount){
        balance = balance + amount;
        System.out.println(amount + "dh deposit success!");
    }

    public void withdraw(double amount){
        if(amount <= balance){
            balance = balance - amount;
            System.out.println(amount + "dh withdraw success!");
        }
        else System.out.println("solde insuffisant");
    }

    public void displayBalance(){
        System.out.println("votre account number: "+ accountNumber);
        System.out.println("votre balance: "+ balance);
    }

}
