import java.util.ArrayList;
import java.util.List;

public class SequentialShopping {
    public static void main(String[] args) {
        List<Double> prices = new ArrayList<>(
                List.of(712.36, 211.4, 1450.0, 9265.12, 599.99)
        );

        double budget = 11000.0;
        double cartTotal = 0.0;
        int purchasedCount = 0;

        while (purchasedCount < prices.size()
                && cartTotal + prices.get(purchasedCount) <= budget) {
            cartTotal += prices.get(purchasedCount);
            purchasedCount++;
        }

        System.out.printf(
                "Куплено товаров: %d на сумму %.2f%n",
                purchasedCount,
                cartTotal
        );

        System.out.printf(
                "Остаток бюджета: %.2f%n",
                budget - cartTotal
        );

        System.out.printf(
                "Не куплено товаров: %d%n",
                prices.size() - purchasedCount
        );
    }
}