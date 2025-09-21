
import java.util.Scanner;


class BankAccount {
    private double balance;


    public BankAccount(double initialBalance){
         this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println(" Invalid amount! Deposit must be greater than 0 ");

        }
    }

    public void withdraw(double amount) {
        if(amount > 0) {
            if(amount <= balance) {
                balance -= amount;
                System.out.println("₹" + amount + " withdraw successfully.");

            } else {
                System.out.println(" Invalid amount! withdrawl must be greater than 0 ");
            }
        } else {
            System.out.println("Invalid amount! Withdrawal must be greater than 0.");
        }
    }

        public double checkBalance() {
            return balance;
       }
    }
    

    class ATM {
        private BankAccount account;

        public ATM(BankAccount account) {
            this.account = account;
        }

        public void showMenu() {
            Scanner sc = new Scanner(System.in);
            int choice;
            
            do {
                System.out.println("\n----- ATM Menu -----");
                System.out.println("1. Check balance");
                System.out.println("2. Deposit money");
                System.out.println("3. Withdraw money");
                System.out.println("4. Exit");
                System.out.println("Enter your choice :");

                choice = sc.nextInt();

            switch (choice) {

             case 1 : 
                  System.out.println("Current Balance: ₹" + account.checkBalance());
                 break;

       case 2:
            System.out.print("Enter amount to deposit: ₹");
            double depositAmount = sc.nextDouble();
            account.deposit(depositAmount);
            break;

        case 3:
             System.out.print("Enter amount to withdraw: ₹");
             double withdrawAmount = sc.nextDouble();
            account.withdraw(withdrawAmount);
            break;

        case 4:
              System.out.println("Thank you for using the ATM. Goodbye!");
              break;

         default:
           System.out.println("Invalid choice! Please try again.");

      }  
            } while (choice != 4);
            sc.close();

    }
}


    public class ATMInterface {
        public static void main(String[] args) {
            BankAccount userAccount = new BankAccount(5000.0);
            ATM atm = new ATM(userAccount);
            atm.showMenu();
        }
    }


