import java.util.ArrayList;
import java.util.List;

public class Prices
{
    public static void main(String[] args)
    {
        List<Double> prices = new ArrayList<>(List.of(712.36, 211.4, 1450.0, 9265.12, 599.99));
        double budget = 11000.0;
        double totalPrices = pricesSum(prices);

        double cartTotal = 0.0;
        int i =0;

        if (budget< totalPrices)
        {
            System.out.println("На все покупки не хватает бюджета, а именно: " + (totalPrices - budget));
        }

        while ((cartTotal+prices.get(i)) < budget)
        {
            cartTotal+=prices.get(i);
            i++;
        }

        System.out.println(
                "\nКуплено: " + i + " товара на сумму " + cartTotal +
                        "\nОстаток бюджета: " + (budget - cartTotal) +
                        "\nНе куплено товаров: " + (prices.size() - i)
        );

    }

    public static double pricesSum(List<Double> prices)
    {
        double sum =0.0;
        for (double price:prices)
        {
            sum+=price;
        }
        return sum;
    }
}
