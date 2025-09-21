import java.util.Scanner;
//AAAA
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Введіть скільки машин ви хочете ввести: ");
        int carNum = input.nextInt();

        Car[] cars = new Car[carNum];

        for (int i = 0; i < carNum; i++) {
            System.out.println("Введіть дані для машини #" + (i + 1));

            System.out.print("ID: ");
            int id = input.nextInt();

            System.out.print("Модель: ");
            String model = input.next();

            System.out.print("Рік випуску: ");
            int year = input.nextInt();

            System.out.print("Ціна: ");
            double price = input.nextDouble();

            System.out.print("Реєстраційний номер: ");
            String number = input.next();

            cars[i] = new Car(id, model, year, price, number);
            System.out.println();
        }

        System.out.print("Введіть модель для пошуку: ");
        String modelA = input.next();
        PrintModels(cars, modelA);

        System.out.print("Введіть модель для пошуку: ");
        String modelB = input.next();
        System.out.print("Скільки років машина повинна бути в експлуатації: ");
        int n = input.nextInt();
        System.out.print("Який зараз рік: ");
        int curYear = input.nextInt();
        PrintModelsWithNYearsExpl(cars, modelB, n, curYear);

        System.out.print("Введіть модель для пошуку: ");
        String modelC = input.next();
        System.out.print("Рік випуску: ");
        int yearC = input.nextInt();
        System.out.print("Мінімальна ціна: ");
        double priceC = input.nextDouble();
        PrintModelsYearAndPrice(cars, modelC, yearC, priceC);

        input.close();
    }

    public static void PrintModels(Car[] cars, String model) {
        for (Car car : cars) {
            if (car.getModel().equals(model)) {
                System.out.println(car);
            }
        }
        System.out.println();
    }

    public static void PrintModelsWithNYearsExpl(Car[] cars, String model, int n, int currentYear) {
        for (Car car : cars) {
            if (car.getModel().equals(model) && currentYear - car.getYear() > n) {
                System.out.println(car);
            }
        }
        System.out.println();
    }

    public static void PrintModelsYearAndPrice(Car[] cars, String model, int year, double price) {
        for (Car car : cars) {
            if (car.getModel().equals(model) && car.getYear() == year && car.getPrice() > price) {
                System.out.println(car);
            }
        }
        System.out.println();
    }
}
