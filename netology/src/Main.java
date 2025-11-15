import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> dealList = new ArrayList<>();

        while (true) {
            System.out.println("\nВыберите операцию: ");
            System.out.println("0. Выход из программы");
            System.out.println("1. Добавить дело");
            System.out.println("2. Показать дела");
            System.out.println("3. Удалить дело по номеру");
            System.out.println("4. Удалить дело по названию");
            System.out.println("5. Удалить дела по ключевому слову");
            System.out.print("Ваш выбор: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    System.out.println("\nВаш список дел: ");
                    for (String d : dealList) {
                        System.out.println((dealList.indexOf(d) + 1) + ". " + d);
                    }
                    System.out.println("\nПрограмма завершена!");
                    return;

                case "1":
                    System.out.print("\nВведите название задачи: ");
                    String deal = scanner.nextLine();
                    dealList.add(deal);
                    System.out.println("Добавлено!");
                    System.out.println("Ваш список дел: ");
                    for (String d : dealList) {
                        System.out.println((dealList.indexOf(d) + 1) + ". " + d);
                    }
                    break;

                case "2":
                    System.out.println("\nВаш список дел: ");
                    for (String d : dealList) {
                        System.out.println((dealList.indexOf(d) + 1) + ". " + d);
                    }
                    break;

                case "3":
                    System.out.print("\nВведите номер для удаления: ");
                    int number = Integer.parseInt(scanner.nextLine());
                    if (number < 1 || number > dealList.size()) {
                        System.out.println("Такой задачи нет.");
                    } else {
                        dealList.remove(number - 1);
                        System.out.println("Успешно удалено!");
                    }
                    System.out.println("Ваш список дел: ");
                    for (String d : dealList) {
                        System.out.println((dealList.indexOf(d) + 1) + ". " + d);
                    }
                    break;

                case "4":
                    System.out.print("\nВведите задачу для удаления: ");
                    String removedDeal = scanner.nextLine();
                    if (dealList.remove(removedDeal)) {
                        System.out.println("Успешно удалено!");
                    } else {
                        System.out.println("Такой задачи нет.");
                    }
                    System.out.println("Ваш список дел: ");
                    for (String d : dealList) {
                        System.out.println((dealList.indexOf(d) + 1) + ". " + d);
                    }
                    break;

                case "5":
                    System.out.print("\nВведите ключевое слово: ");
                    String keyWord = scanner.nextLine();
                    ArrayList<String> col = new ArrayList<>();
                    for (String removedByKey : dealList) {
                        String[] array = removedByKey.split(" ");
                        for (String word : array) {
                            if (word.equalsIgnoreCase(keyWord)) {
                                col.add(removedByKey);
                            }
                        }
                    }
                    if (col.isEmpty()) {
                        System.out.println("Нет задач с таким ключевым словом.");
                    } else {
                        dealList.removeAll(col);
                    }
                    System.out.println("Ваш список дел: ");
                    for (String d : dealList) {
                        System.out.println((dealList.indexOf(d) + 1) + ". " + d);
                    }
                    break;

                default:
                    System.out.println("Ввод номера операции некорректный.");
                    break;
            }
        }
    }
}