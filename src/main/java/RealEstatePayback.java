import java.util.Scanner;

public class RealEstatePayback
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите стоиомсть недвижимости: ");
        float propertyPrice = sc.nextFloat();

        System.out.print("Введите аренду за месяц: ");
        float monthlyRent = sc.nextFloat();

        System.out.print("Введите годовую индексацию (%) : ");
        float yearlyIndexation = sc.nextFloat();

        if (propertyPrice <= 0 || monthlyRent <= 0 || yearlyIndexation < 0)
        {
            System.out.println(
                    "Стоимость и аренда должны быть больше нуля, а индексация — не меньше нуля."
            );
            return;
        }

        float totalEarned = 0;
        int months = 0;

        while (totalEarned < propertyPrice)
        {
            months++;
            totalEarned+=monthlyRent;
            if ((months%12==0))
            {
                monthlyRent*=1 + (yearlyIndexation/100);
            }
        }

        System.out.print("\nСрок окупаемости составит "+ (months/12)+ " лет и "+ (months%12)+ " месяцев\nВсего месяцев: " + months + "\nЗаработано: "+totalEarned);
    }
}
