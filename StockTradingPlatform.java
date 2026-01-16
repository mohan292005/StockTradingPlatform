import java.util.*;


class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    void updatePrice(double newPrice) {
        this.price = newPrice;
    }
}


class Transaction {
    String stockSymbol;
    int quantity;
    double price;
    String type;

    Transaction(String stockSymbol, int quantity, double price, String type) {
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
    }
}

class User {
    String name;
    double balance;
    Map<String, Integer> portfolio = new HashMap<>();
    List<Transaction> transactions = new ArrayList<>();

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;
        if (balance >= cost) {
            balance -= cost;
            portfolio.put(stock.symbol,
                    portfolio.getOrDefault(stock.symbol, 0) + quantity);
            transactions.add(new Transaction(stock.symbol, quantity, stock.price, "BUY"));
            System.out.println("Stock purchased successfully!");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void sellStock(Stock stock, int quantity) {
        int owned = portfolio.getOrDefault(stock.symbol, 0);
        if (owned >= quantity) {
            balance += stock.price * quantity;
            portfolio.put(stock.symbol, owned - quantity);
            transactions.add(new Transaction(stock.symbol, quantity, stock.price, "SELL"));
            System.out.println("Stock sold successfully!");
        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    void showPortfolio() {
        System.out.println("\n--- Portfolio ---");
        for (String symbol : portfolio.keySet()) {
            System.out.println(symbol + " : " + portfolio.get(symbol) + " shares");
        }
        System.out.println("Balance: ₹" + balance);
    }
}


public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stock apple = new Stock("AAPL", 150.0);
        Stock google = new Stock("GOOG", 2800.0);

        User user = new User("Mohan", 10000);

        while (true) {
            System.out.println("\n--- Stock Trading Platform ---");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("AAPL : ₹" + apple.price);
                    System.out.println("GOOG : ₹" + google.price);
                    break;

                case 2:
                    System.out.print("Enter stock (AAPL/GOOG): ");
                    String buySymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    if (buySymbol.equalsIgnoreCase("AAPL"))
                        user.buyStock(apple, buyQty);
                    else if (buySymbol.equalsIgnoreCase("GOOG"))
                        user.buyStock(google, buyQty);
                    else
                        System.out.println("Invalid stock!");
                    break;

                case 3:
                    System.out.print("Enter stock (AAPL/GOOG): ");
                    String sellSymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    if (sellSymbol.equalsIgnoreCase("AAPL"))
                        user.sellStock(apple, sellQty);
                    else if (sellSymbol.equalsIgnoreCase("GOOG"))
                        user.sellStock(google, sellQty);
                    else
                        System.out.println("Invalid stock!");
                    break;

                case 4:
                    user.showPortfolio();
                    break;

                case 5:
                    System.out.println("Thank you for trading!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}