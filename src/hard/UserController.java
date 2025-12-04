package hard;

public class UserController {
    private final UserModel model;
    private final UserView view;

    public UserController(UserModel model, UserView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {
        while (true) {
            view.showMenu();
            int choice = view.getUserChoice();

            switch (choice) {
                case 1 -> encryptFile();
                case 2 -> decryptFile();
                case 3 -> {
                    view.showMessage("Программа завершена.");
                    view.close();
                    return;
                }
                default -> view.showMessage("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private void encryptFile() {
        try {
            String inPath = view.getInputPath();
            String outPath = view.getOutputPath();
            int shift = view.getShift();

            model.encrypt(inPath, outPath, shift);
            view.showMessage("Файл успешно зашифрован!");

        } catch (Exception e) {
            view.showMessage("Ошибка: " + e.getMessage());
        }
    }

    private void decryptFile() {
        try {
            String inPath = view.getInputPath();
            String outPath = view.getOutputPath();
            int shift = view.getShift();

            model.decrypt(inPath, outPath, shift);
            view.showMessage("Файл успешно расшифрован!");

        } catch (Exception e) {
            view.showMessage("Ошибка: " + e.getMessage());
        }
    }
}