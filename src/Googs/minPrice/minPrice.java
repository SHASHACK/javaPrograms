package Googs.minPrice;


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

class PriceUpdate {
    int day;
    int price;

    PriceUpdate(int day, int price) {
        this.day = day;
        this.price = price;
    }
}
public class minPrice {
    static final int windowSize =30;
    public static void main(String[] args) {
        List<PriceUpdate> updates = List.of(
                new PriceUpdate(1,100),
                new PriceUpdate(3,95),
                new PriceUpdate(8,110),
                new PriceUpdate(10,90),
                new PriceUpdate(15,105),
                new PriceUpdate(22,85),
                new PriceUpdate(40,120),
                new PriceUpdate(50,80),
                new PriceUpdate(900,800)
        );

        System.out.println(Arrays.toString(minNext30Days(updates)));
    }

    private static int[] minNext30Days(List<PriceUpdate> updates) {
        int n = updates.size();
        int[] result = new int[n];
        Deque<Integer> dq = new ArrayDeque<>();

        int start = 0;

        for (int i = 0; i < n; i++) {
            int windowEnd = updates.get(i).day + 30;

            // Add all updates that enter the window
            while (start < n && updates.get(start).day <= windowEnd) {
                while (!dq.isEmpty() && updates.get(dq.peekLast()).price >= updates.get(start).price) {
                    System.out.println("peeked last item of queue: "+updates.get(dq.peekLast()).price + "  || current item : "+updates.get(start).price);
                    dq.pollLast();
                }
                dq.offerLast(start);

                System.out.println("added new item: "+start + "   item details: "+ updates.get(start).price);
                System.out.println("dq: "+dq);
                start++;
            }

            // Remove expired updates
            while (!dq.isEmpty() && updates.get(dq.peekFirst()).day < updates.get(i).day) {
                dq.pollFirst();
            }

            result[i] = updates.get(dq.peekFirst()).price;
        }
        return result;
    }

}
