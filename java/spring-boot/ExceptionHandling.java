class InsufficientBalanceException extends RuntimeException{
    public InsufficientBalanceException(String message){
        super(message);
    }
}


class BankAccount{
    private double balance;

    public BankAccount(double amount){
        balance = amount;
    }

    public void withdraw(int amount) throws InsufficientBalanceException{
        if(amount > balance) throw new InsufficientBalanceException("Provided amount is more than balance to withdraw..");
        if(amount < 0) throw new IllegalArgumentException("Provided amount is less than balance to withdraw..");

        balance -= amount;
        System.out.println("Amount withdraw sussesfuly, Available balance rs-"+this.balance);
    }

}





public class ExceptionHandling {

    public static void main(String args[]){
        System.out.println("Welcome to Exception Handling ...");

            BankAccount acc = new BankAccount(2000);
            try{
                acc.withdraw(5000);
            }catch(InsufficientBalanceException e){
                System.out.println(e.getMessage());
            }
            acc.withdraw(1500);
    }
}