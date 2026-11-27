import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance = 0.0;
        boolean Runnning = true;

        System.out.println("===== Welcome To The Banking System =====");

        while (Runnning) {
            System.out.println("\n Please choose the following");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money ");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Current Balance");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.printf("Current Balance: ", balance);
                    break;
                
                case 2:
                    System.out.print("Enter Deposit Amount:");
                    double Deposit = scanner.nextDouble();
                    if (Deposit > 0) {
                        balance += Deposit;
                        System.out.printf("Successfully deposited $%.2f%n", Deposit);

                    }   else
                        System.out.println("Invalid amount. Please enter a positive number");
                    
                    
                    {
                        break;

                    }
                case 3:
                    System.out.println("Enter withdrawl amount: ");
                    double = withdrawAmount = scanner.nextDouble();
                    if (withdrawAmount > balance) {
                        System.out.println("Insufficient funds!");
                    }else if (withdrawAmount <= 0) {

                    }



            }





        }
        


    }
    
}
