//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
          // make object of class Hdfc
        Hdfc myAccount = new Hdfc("Avinash","abc",2000);
        System.out.println(myAccount.getAccountNumber());

        myAccount.deposit(1000);

        System.out.println(myAccount.checkBalance("abc"));

        myAccount.withdraw(500,"abc");

        myAccount.changePassword("abc","avi");

        // withdraw again after changing the password
        myAccount.withdraw(600,"abc");
        myAccount.withdraw(600,"avi");

        System.out.println(myAccount.calculateInterest(2));
    }
}