import dao.Accountdao;
import dao.Transactiondao;
import java.util.Scanner;
import model.Accounts;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        Accountdao acd = new Accountdao();
        Transactiondao trd = new Transactiondao();

        while (true) {
            System.out.println("\n1: Create account 2: Add Money 3: login 4: check current balance 5: deposite 6: withdraw 7: Transfer Money 8: Mini Statement 9: Remove Account 10: Exit");
            int ch = input.nextInt();

            if (ch == 1) {
                acd.createAccount();
            }else if(ch==2){
                    System.out.println("Enter Account no., amount");
                    acd.addMoney(input.nextInt(), input.nextDouble());
            }else if (ch == 3) {
                System.out.println("Enter account no. and pin:");
                int accNo = input.nextInt();
                String pin = input.next();
                Accounts loggedIn = acd.login(accNo, pin);
                if (loggedIn != null) {
                    System.out.println("Welcome, " + loggedIn.name + "!");
                } else {
                    System.out.println("Invalid account number or pin.");
                }
            } else if (ch == 4) {
                System.out.println("Enter account No.:");
                acd.checkBalance(input.nextInt());
            } else if (ch == 5) {
                System.out.println("Enter account No. and amount:");
                trd.deposite(input.nextInt(), input.nextDouble());
            } else if (ch == 6) {
                System.out.println("Enter account No. and amount:");
                trd.withdraw(input.nextInt(), input.nextDouble());
            } else if (ch == 7) {
                System.out.println("Enter from_acc, to_acc, and amount:");
                trd.transferMoney(input.nextInt(), input.nextInt(), input.nextDouble());
            } else if (ch == 8) {
                System.out.println("Enter account No.:");
                trd.miniStatement(input.nextInt());
            }else if(ch==9){
                System.out.println("Enter Account no: ");
                acd.RemoveAcc(input.nextInt());
            } 
            else {
                break;
            }
        }
        input.close();
    }
}