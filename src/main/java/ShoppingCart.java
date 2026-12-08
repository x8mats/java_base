import java.util.Arrays;

public class ShoppingCart
{
    public static void main(String[] args)
    {
        String[] massive= new String[5];
        String[] items={"Кроссовки", "Футболка", "Рюкзак", "Джинсы", "Носки"};
        double[] prices={1990, 450, 3200, 890, 150};

        double budget = 5000;




        //Вывод товаров и цены
        for (int i = 0; i<items.length; i++)
        {
            System.out.println(items[i] + " стоит " + prices[i]);
        }

        //Вывести сумму корзины
        double total = 0;
        for (double price:prices)
        {
            total+=price;
        }
        System.out.println("\n\nСумма корзины: " + total);

        //Хватает ли денег
        System.out.println("Бюджет " + budget);

        if (budget>total)
        {
            System.out.println("После покупки осталось: " + (budget-total));
        }
        else if (budget==total)
        {
            System.out.println("Денег хватило ровно на покупки");
        }
        else
        {
            System.out.println("На покупки не хватило: " + (total-budget));
        }

    }
}
