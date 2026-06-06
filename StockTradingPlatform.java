import java.util.ArrayList;
import java.util.Scanner;

class Share {

    String name;
    double amount;

    public Share(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }
}

public class StockTradingPlatform {

    static Scanner input = new Scanner(System.in);

    static ArrayList<Share> shares = new ArrayList<>();

    static double wallet = 10000.0;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Balance");
            System.out.println("2. Buy Stock");
            System.out.println("3. View Portfolio");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int option = input.nextInt();
            input.nextLine();

            if (option == 1) {

                showBalance();

            } else if (option == 2) {

                purchaseStock();

            } else if (option == 3) {

                displayPortfolio();

            } else if (option == 4) {

                System.out.println("Thank you!");
                break;

            } else {

                System.out.println("Invalid choice!");
            }
        }
    }

    static void showBalance() {

        System.out.println("Current Balance: $" + wallet);
    }

    static void purchaseStock() {

        System.out.print("Enter stock name: ");
        String stock = input.nextLine();

        System.out.print("Enter stock price: ");
        double cost = input.nextDouble();

        if (cost > wallet) {

            System.out.println("Insufficient balance!");
            return;
        }

        wallet = wallet - cost;

        Share obj = new Share(stock, cost);
        shares.add(obj);

        System.out.println("Stock purchased successfully!");
    }

    static void displayPortfolio() {

        System.out.println("\n===== YOUR PORTFOLIO =====");

        if (shares.size() == 0) {

            System.out.println("No stocks purchased.");
            return;
        }

        for (int i = 0; i < shares.size(); i++) {

            Share s = shares.get(i);

            System.out.println(
                "Stock: " + s.name +
                " | Price: $" + s.amount
            );
        }
    }
}