import java.util.HashMap;
import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> market = new HashMap<>();
        HashMap<String, Integer> portfolio = new HashMap<>();

        market.put("TCS", 3500);
        market.put("INFY", 1500);
        market.put("WIPRO", 500);

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\nMarket Data:");
                    for (String stock : market.keySet()) {
                        System.out.println(stock + " : ₹" + market.get(stock));
                    }
                    break;

                case 2:
                    System.out.print("Enter Stock Name: ");
                    String buyStock = sc.nextLine().toUpperCase();

                    if (market.containsKey(buyStock)) {
                        portfolio.put(
                                buyStock,
                                portfolio.getOrDefault(buyStock, 0) + 1
                        );
                        System.out.println("Stock Purchased Successfully!");
                    } else {
                        System.out.println("Stock Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Stock Name: ");
                    String sellStock = sc.nextLine().toUpperCase();

                    if (portfolio.containsKey(sellStock)
                            && portfolio.get(sellStock) > 0) {

                        portfolio.put(
                                sellStock,
                                portfolio.get(sellStock) - 1
                        );

                        System.out.println("Stock Sold Successfully!");
                    } else {
                        System.out.println("You Don't Own This Stock!");
                    }
                    break;

                case 4:
                    System.out.println("\nYour Portfolio:");

                    if (portfolio.isEmpty()) {
                        System.out.println("No Stocks Purchased Yet.");
                    } else {
                        for (String stock : portfolio.keySet()) {
                            System.out.println(
                                    stock + " : " +
                                    portfolio.get(stock) + " Share(s)"
                            );
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}