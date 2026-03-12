import java.util.*;
public class Ecommerence {

    static HashMap<String, Integer> tickets = new HashMap<>();
    static Queue<Integer> waitingList = new LinkedList<>();

    public static void checkTickets(String concert) {
        int available = tickets.getOrDefault(concert, 0);
        System.out.println("checkTickets(\"" + concert + "\") → " + available + " tickets available");
    }

    public static void bookTicket(String concert, int userId) {

        int available = tickets.getOrDefault(concert, 0);

        if (available > 0) {

            tickets.put(concert, available - 1);

            System.out.println(
                    "bookTicket(\"" + concert + "\", userId=" + userId +
                            ") → Booking Success, " + (available - 1) + " tickets remaining"
            );

        } else {

            waitingList.add(userId);

            System.out.println(
                    "bookTicket(\"" + concert + "\", userId=" + userId +
                            ") → Added to waiting list, position #" + waitingList.size()
            );
        }
    }

    public static void main(String[] args) {

        tickets.put("AR_RAHMAN_CONCERT", 5);

        checkTickets("AR_RAHMAN_CONCERT");

        bookTicket("AR_RAHMAN_CONCERT", 101);
        bookTicket("AR_RAHMAN_CONCERT", 102);
        bookTicket("AR_RAHMAN_CONCERT", 103);
        bookTicket("AR_RAHMAN_CONCERT", 104);
        bookTicket("AR_RAHMAN_CONCERT", 105);

        // Tickets finished
        bookTicket("AR_RAHMAN_CONCERT", 106);
    }
}