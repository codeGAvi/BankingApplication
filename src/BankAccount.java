public interface BankAccount {

    // functions for banking application/Interface
    int checkBalance(String password);
    int deposit(int amount);      // returns new balance
    void withdraw (int amount,String password);    // print available balance

    void changePassword(String CurrentPassword, String newPassword);

    double calculateInterest(int years);
}
