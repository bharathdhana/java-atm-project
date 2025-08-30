package src.atm;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Scanner;

public class OptionsMenu extends Account {
    Scanner menuInput = new Scanner(System.in);
    DecimalFormat localMoney = new DecimalFormat("'$'###,##0.00");

    HashMap<Integer, Integer> data = new HashMap<>();

    public OptionsMenu() {
        // Sample login credentials
        data.put(101, 12345);
        data.put(102, 10101);
    }

    public void getLogin() throws IOException {
        int x = 1;
        do {
            try {
                System.out.println("Welcome to ATM");
                System.out.print("Enter Customer Number: ");
                setCustomerNumber(menuInput.nextInt());

                System.out.print("Enter PIN number: ");
                setPinNumber(menuInput.nextInt());
            } catch (Exception e) {
                System.out.println("\nInvalid input. Please enter numeric values only.\n");
                menuInput.nextLine(); // clear invalid input
                continue; // restart loop
            }

            int cn = getCustomerNumber();
            int pin = getPinNumber();

            if (data.containsKey(cn) && data.get(cn) == pin) {
                getAccountType();
                x = 2; // exit after successful login
            } else {
                System.out.println("\nWrong Customer Number or PIN Number\n");
            }

        } while (x == 1);
    }

    public void getAccountType() {
        int selection;
        do {
            System.out.println("\nSelect the Account you want to access: ");
            System.out.println("Type 1 - Checking Account");
            System.out.println("Type 2 - Saving Account");
            System.out.println("Type 3 - Exit");
            System.out.print("Choice: ");

            selection = menuInput.nextInt();

            switch (selection) {
                case 1 -> getChecking();
                case 2 -> getSaving();
                case 3 -> System.out.println("Thank you for using this ATM, Come Again.");
                default -> System.out.println("\nInvalid choice.\n");
            }
        } while (selection != 3);
    }

    public void getChecking() {
        int selection;
        do {
            System.out.println("\nChecking Account: ");
            System.out.println("Type 1 - View Balance");
            System.out.println("Type 2 - Withdraw Funds");
            System.out.println("Type 3 - Deposit Funds");
            System.out.println("Type 4 - Back to Main Menu");
            System.out.print("Choice: ");

            selection = menuInput.nextInt();

            switch (selection) {
                case 1 -> System.out.println("Checking Account Balance: " + localMoney.format(getCheckingBalance()));
                case 2 -> getCheckingWithdrawInput();
                case 3 -> getCheckingDepositInput();
                case 4 -> {
                }
                default -> System.out.println("\nInvalid choice.\n");
            }
            // return to main menu
                    } while (selection != 4);
    }

    public void getSaving() {
        int selection;
        do {
            System.out.println("\nSaving Account: ");
            System.out.println("Type 1 - View Balance");
            System.out.println("Type 2 - Withdraw Funds");
            System.out.println("Type 3 - Deposit Funds");
            System.out.println("Type 4 - Back to Main Menu");
            System.out.print("Choice: ");

            selection = menuInput.nextInt();

            switch (selection) {
                case 1 -> System.out.println("Saving Account Balance: " + localMoney.format(getSavingBalance()));
                case 2 -> getSavingWithdrawInput();
                case 3 -> getSavingDepositInput();
                case 4 -> {
                }
                default -> System.out.println("\nInvalid choice.\n");
            }
            // return to main menu
        } while (selection != 4);
    }
     public DecimalFormat getLocalMoney() {
        return localMoney;
    }

    public void setLocalMoney(DecimalFormat localMoney) {
        this.localMoney = localMoney;
    }

   
  
}
