import java.util.Scanner;
import ru.netology.service.CustomsService;

class Main {
    public static void main(String[] agrs) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать в калькулятор пошлины!");
        System.out.print("Введите цену товара(в руб.): ");
        int price = scanner.nextInt();
        System.out.print("Введите вес товара(в кг.) ");
        int weight = scanner.nextInt();
        int customs = CustomsService.calculateCustoms(price, weight);
        System.out.println("Размер пошлины составит: " + customs + " руб.");
        scanner.close();
    }
}
