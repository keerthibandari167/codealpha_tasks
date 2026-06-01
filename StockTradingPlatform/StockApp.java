import java.util.*;

class Stock {
    String name;
    int price;

    Stock(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    int balance = 10000;

    void buy(Stock stock, int qty) {
        int cost = stock.price * qty;

        if (balance >= cost) {
            balance -= cost;
            holdings.put(stock.name,
                    holdings.getOrDefault(stock.name, 0) + qty);

            System.out.println("Bought " + qty + " shares of " + stock.name);
        } else {
            System.out.println("Not enough balance!");
        }
    }

    void sell(Stock stock, int qty) {
        if (holdings.getOrDefault(stock.name, 0) >= qty) {
            holdings.put(stock.name, holdings.get(stock.name) - qty);
            balance += stock.price * qty;

            System.out.println("Sold " + qty + " shares of " + stock.name);
        } else {
            System.out.println("Not enough stocks to sell!");
        }
    }

    void showPortfolio() {
        System.out.println("\n===== PORTFOLIO =====");
        System.out.println("Balance: " + balance);
        System.out.println("Holdings: " + holdings);
    }
}

public class StockApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock apple = new Stock("Apple", 150);
        Stock tesla = new Stock("Tesla", 300);

        Portfolio p = new Portfolio();

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. Buy Stock");
            System.out.println("2. Sell Stock");
            System.out.println("3. View Portfolio");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Choose Stock: 1. Apple  2. Tesla");
                    int buyChoice = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int bqty = sc.nextInt();

                    if (buyChoice == 1)
                        p.buy(apple, bqty);
                    else
                        p.buy(tesla, bqty);
                    break;

                case 2:
                    System.out.println("Choose Stock: 1. Apple  2. Tesla");
                    int sellChoice = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int sqty = sc.nextInt();

                    if (sellChoice == 1)
                        p.sell(apple, sqty);
                    else
                        p.sell(tesla, sqty);
                    break;

                case 3:
                    p.showPortfolio();
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
