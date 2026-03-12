import java.util.*;

public class Ecommerence {

    static HashMap<String, Integer> stock = new HashMap<>();
    static Queue<Integer> waitingList = new LinkedList<>();

    public static void checkStock(String product) {
        int available = stock.getOrDefault(product, 0);
        System.out.println("checkStock(\"" + product + "\") → " + available + " units available");
    }

    public static void purchaseItem(String product, int userId) {

        int available = stock.getOrDefault(product, 0);

        if (available > 0) {

            stock.put(product, available - 1);

            System.out.println(
                    "purchaseItem(\"" + product + "\", userId=" + userId +
                            ") → Success, " + (available - 1) + " units remaining"
            );

        } else {

            waitingList.add(userId);

            System.out.println(
                    "purchaseItem(\"" + product + "\", userId=" + userId +
                            ") → Added to waiting list, position #" + waitingList.size()
            );
        }
    }

    public static void main(String[] args) {

        stock.put("IPHONE15_256GB", 100);

        checkStock("IPHONE15_256GB");

        purchaseItem("IPHONE15_256GB", 12345);
        purchaseItem("IPHONE15_256GB", 67890);

        for (int i = 0; i < 98; i++) {
            purchaseItem("IPHONE15_256GB", 20000 + i);
        }

        purchaseItem("IPHONE15_256GB", 99999);
    }
}