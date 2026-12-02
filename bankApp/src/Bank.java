public class Bank {
    private String pin;

    private double balance;

    public Bank(String pin, double balance) {

        this.balance = 0;
    }

    public Bank() {

    }

    public double getBalance() {

        return balance;
    }

    public void setBalance(double balance) {

        this.balance = balance;
    }


    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }


    public double deposit(double deposit,String accountNumber) {
        if(deposit <= 0){
            System.out.println("Deposit must be greater than zero");
         }

        double depositedAmount = deposit + getBalance();
        setBalance(depositedAmount);
         return getBalance();
    }


public double withdraw(double withdraw, String accountNumber, String number) {
     if (withdraw >  getBalance() || withdraw <= 0) {
        System.out.println("Insufficient Funds");
        return getBalance();
    }
    String password = "";
    if (getPin() == password) {
        double withDrawAmount =  getBalance()-withdraw;
        setBalance(withDrawAmount);

    } else {
        System.out.println("Incorrect Pin");
    }
    return  getBalance();
 }
    public double checkBalance(String pin) {
        if (getPin() == pin) {
            return getBalance();
        }
        else {
            System.out.println("Incorrect Pin");
        }
        return getBalance();
    }
    }

