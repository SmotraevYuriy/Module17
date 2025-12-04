package hard;

import java.util.Scanner;

public class UserView {
    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("=== ШИФРАТОР/ДЕШИФРАТОР ===");
        System.out.println("1. Зашифровать файл");
        System.out.println("2. Расшифровать файл");
        System.out.println("3. Выход");
        System.out.print("Выберите действие (1–3): ");
    }

    public int getUserChoice() {
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    public String getInputPath() {
        System.out.print("Путь к входному файлу: ");
        return scanner.nextLine().trim();
    }

    public String getOutputPath() {
        System.out.print("Путь к выходному файлу: ");
        return scanner.nextLine().trim();
    }

    public int getShift() {
        System.out.print("Сдвиг (целое число): ");
        return scanner.nextInt();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void close() {
        scanner.close();
    }
}
