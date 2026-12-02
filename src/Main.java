import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final List<String> tasks = new ArrayList<>();
    private static final List<Boolean> completed = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("TaskList — простой список задач");

        while (true) {
            System.out.println("\nКоманды: add, list, done, exit");
            System.out.print("> ");
            String command = scanner.nextLine().trim().toLowerCase();

            switch (command) {
                case "add":
                    System.out.print("Название задачи: ");
                    String task = scanner.nextLine().trim();
                    if (task.isEmpty()) {
                        System.out.println("Название не может быть пустым.");
                    } else {
                        tasks.add(task);
                        completed.add(false);
                        System.out.println("Задача добавлена.");
                    }
                    break;
                case "list":
                    if (tasks.isEmpty()) {
                        System.out.println("Список задач пуст.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            String status = completed.get(i) ? "[x]" : "[ ]";
                            System.out.println((i + 1) + ". " + status + " " + tasks.get(i));
                        }
                    }
                    break;
                case "done":
                    System.out.print("Номер задачи: ");
                    try {
                        int number = Integer.parseInt(scanner.nextLine().trim());
                        if (number < 1 || number > tasks.size()) {
                            System.out.println("Задачи с таким номером нет.");
                        } else {
                            completed.set(number - 1, true);
                            System.out.println("Задача отмечена выполненной.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Введите целое число.");
                    }
                    break;
                case "exit":
                    System.out.println("До свидания!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неизвестная команда.");
            }
        }
    }
}
