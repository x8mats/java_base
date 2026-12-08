import java.util.ArrayList;
import java.util.List;

public class BudgetCheck {
    public static void main(String[] args) {
        List<Double> prices = new ArrayList<>(
                List.of(712.36, 211.4, 1450.0, 9265.12, 599.99)
        );

        double budget = 11000.0;
        double totalPrice = pricesSum(prices);

        System.out.printf("Общая стоимость товаров: %.2f%n", totalPrice);
        System.out.printf("Бюджет: %.2f%n", budget);

        if (budget >= totalPrice) {
            System.out.printf(
                    "Бюджета хватает. Остаток: %.2f%n",
                    budget - totalPrice
            );
        } else {
            System.out.printf(
                    "Бюджета не хватает. Недостаёт: %.2f%n",
                    totalPrice - budget
            );
        }
    }

    public static double pricesSum(List<Double> prices) {
        double sum = 0.0;

        for (double price : prices) {
            sum += price;
        }

        return sum;
    }
}