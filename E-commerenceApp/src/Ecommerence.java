import java.util.*;
public class Ecommerence {

    static HashMap<String, Integer> products = new HashMap<>();
    static Queue<Integer> waitingList = new LinkedList<>();

    public static void checkStock(String product) {
        int available = products.getOrDefault(product, 0);
        System.out.println("checkStock(\"" + product + "\") → " + available + " items available");
    }

    public static void buyProduct(String product, int userId) {

        int available = products.getOrDefault(product, 0);

        if (available > 0) {

            products.put(product, available - 1);

            System.out.println(
                    "buyProduct(\"" + product + "\", userId=" + userId +
                            ") → Purchase Success, " + (available - 1) + " items remaining"
            );

        } else {

            waitingList.add(userId);

            System.out.println(
                    "buyProduct(\"" + product + "\", userId=" + userId +
                            ") → Added to waiting list, position #" + waitingList.size()
            );
        }
    }

    public static void main(String[] args) {

        products.put("LIMITED_SNEAKER_X", 3);

        checkStock("LIMITED_SNEAKER_X");

        buyProduct("LIMITED_SNEAKER_X", 201);
        buyProduct("LIMITED_SNEAKER_X", 202);
        buyProduct("LIMITED_SNEAKER_X", 203);

        // Stock finished
        buyProduct("LIMITED_SNEAKER_X", 204);
    }
}