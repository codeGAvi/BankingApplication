import java.util.UUID;

public class Hdfc implements BankAccount{
     // required member attributes
    private  String AccountNumber;
    private  String holderName;
    private int Balance;
    private  String Orgpassword;   // this is not same password as in checkbalance
    public final double rateOfInterest;

  // make constructor
    Hdfc(String holderName, String Orgpassword, int Balance){
        this.AccountNumber = String.valueOf(UUID.randomUUID()); // this will be generated randomly. bcz it's unique
        this.Orgpassword = Orgpassword;
        this.Balance = Balance;
        this.rateOfInterest = 7.5;    // this is final
    }


    // getter and setter
    public String getAccountNumber() {
        return AccountNumber;
    }

    public String getHolderName(){
        return holderName;
    }

    public double getRateOfInterest(){
        return rateOfInterest;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }


    @Override
    public int checkBalance(String password) {
        if(this.Orgpassword.equals(password)) {
            return this.Balance;
        }
        return -1;
    }

    @Override
    public int deposit(int amount) {
        this.Balance += amount;
        return Balance;  // update balance
    }

    @Override
    public void withdraw(int amount, String password) {
        if(!this.Orgpassword.equals(password)){
            System.out.println("Invalid Password");
            return;
        }
        if(amount>this.Balance){
            System.out.println("Insufficient Balance");
            return;
        }
        // update balance also
        this.Balance -= amount;
        System.out.println("Availlable Balance : " + this.Balance);
    }

    @Override
    public void changePassword(String oldPassword, String newPassword) {
         if(!this.Orgpassword.equals(oldPassword)){
             System.out.println("wrong password");
             //return;
         }
         this.Orgpassword = newPassword;   // original password me new password dal
        System.out.println("password changed successfully");
    }

    @Override
    public double calculateInterest(int years) {
        return (this.Balance*rateOfInterest*years)/100;
    }
}
