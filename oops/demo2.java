import java.util.*;

class BankAccount{

    private int balance ;  //private to restrict the direct accesss

    public void setBalance( int balance){

        this.balance= balance;
    }

    public int getBalance(){
        return balance;
    }
}


public class demo2{

    public static void main(String[] args) {
        
        BankAccount account = new BankAccount();

        account.setBalance(5000);

        System.out.println("Balance :" + account.getBalance());



    }
}



/*BankAccount account = new BankAccount();
        ↓
Creates BankAccount object
        ↓
account.setBalance(5000)
        ↓
balance = 5000
        ↓
account.getBalance()
        ↓
returns 5000
        ↓
prints Balance: 5000 */